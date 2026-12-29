// default package

import android.content.Context;
import android.text.SpannableString;
import android.text.TextUtils;
import android.view.ViewGroup;
import java.util.ArrayList;
import java.util.Locale;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class dk5 extends bh9 {
    public final Context c;
    public ArrayList d = new ArrayList();
    public ArrayList e = new ArrayList();
    public va5 f;
    public String h;
    public int n;
    public final /* synthetic */ ek5 r;

    public dk5(ek5 ek5Var, Context context) {
        this.r = ek5Var;
        this.c = context;
        C(true);
    }

    @Override // bh9
    public final boolean D(ci9 ci9Var) {
        return d(ci9Var.b()) == 0;
    }

    public final void E(String str) {
        ek5 ek5Var = this.r;
        if (ek5Var.R) {
            boolean isEmpty = TextUtils.isEmpty(str);
            ch9 ch9Var = ek5Var.d;
            if (isEmpty) {
                ch9Var.setBackground(null);
            } else {
                ane.h(yle.X5, ek5Var.getResourceProvider(), ch9Var);
            }
        }
        if (this.n != 0) {
            ek5Var.getConnectionsManager().cancelRequest(this.n, true);
            this.n = 0;
        }
        va5 va5Var = this.f;
        if (va5Var != null) {
            nm.r(va5Var);
            this.f = null;
        }
        this.h = null;
        int b = b();
        if (b > 0) {
            this.d.clear();
            this.e.clear();
            q(0, b);
        }
        boolean isEmpty2 = TextUtils.isEmpty(str);
        scb scbVar = ek5Var.b;
        if (isEmpty2) {
            scbVar.setVisibility(8);
            ek5Var.b.e(false, true);
            return;
        }
        int visibility = scbVar.getVisibility();
        scb scbVar2 = ek5Var.b;
        if (visibility != 0) {
            scbVar2.setVisibility(0);
            ek5Var.b.e(true, false);
        } else {
            scbVar2.e(true, true);
        }
        va5 va5Var2 = new va5(this, str, (byte) 11);
        this.f = va5Var2;
        nm.i3(va5Var2, 300L);
    }

    @Override // gh9
    public final int b() {
        return this.e.size() + this.d.size() + (!this.e.isEmpty() ? 1 : 0);
    }

    @Override // gh9
    public final long c(int i) {
        if (d(i) != 0) {
            return -1L;
        }
        ArrayList arrayList = i > this.d.size() ? this.e : this.d;
        if (i > this.d.size()) {
            i = (i - this.d.size()) - 1;
        }
        return ((TLRPC.TL_messages_stickerSet) arrayList.get(i)).set.id;
    }

    @Override // gh9
    public final int d(int i) {
        return this.d.size() == i ? 1 : 0;
    }

    @Override // gh9
    public final void t(ci9 ci9Var, int i) {
        ArrayList arrayList;
        if (d(i) != 0) {
            return;
        }
        boolean z = i > this.d.size();
        if (z) {
            arrayList = this.e;
            i = (i - this.d.size()) - 1;
        } else {
            arrayList = this.d;
        }
        kdb kdbVar = (kdb) ci9Var.a;
        TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) arrayList.get(i);
        kdbVar.d(tL_messages_stickerSet, i != arrayList.size() - 1, !z);
        String str = this.h;
        String lowerCase = str != null ? str.toLowerCase(Locale.ROOT) : "";
        ek5 ek5Var = this.r;
        ule resourceProvider = ek5Var.getResourceProvider();
        TLRPC.StickerSet stickerSet = tL_messages_stickerSet.set;
        String str2 = stickerSet.title;
        Locale locale = Locale.ROOT;
        int indexOf = str2.toLowerCase(locale).indexOf(lowerCase);
        if (indexOf != -1) {
            SpannableString spannableString = new SpannableString(stickerSet.title);
            spannableString.setSpan(new bt4(yle.k6, resourceProvider), indexOf, lowerCase.length() + indexOf, 0);
            kdbVar.b.setText(spannableString);
        }
        int indexOf2 = stickerSet.short_name.toLowerCase(locale).indexOf(lowerCase);
        if (indexOf2 != -1) {
            String str3 = stickerSet.emojis ? "t.me/addemoji/" : "t.me/addstickers/";
            int length = str3.length() + indexOf2;
            SpannableString spannableString2 = new SpannableString(str3 + stickerSet.short_name);
            spannableString2.setSpan(new bt4(yle.k6, resourceProvider), length, lowerCase.length() + length, 0);
            kdbVar.c.setText(spannableString2);
        }
        TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = ek5Var.r;
        kdbVar.b(tL_messages_stickerSet.set.id == (tL_messages_stickerSet2 != null ? tL_messages_stickerSet2.set.id : ek5Var.l0(ek5Var.w) != null ? ek5Var.l0(ek5Var.w).id : 0L), false);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // gh9
    public final ci9 x(ViewGroup viewGroup, int i) {
        kdb kdbVar;
        if (i != 0) {
            int i2 = yle.v6;
            ek5 ek5Var = this.r;
            bm5 bm5Var = new bm5(this.c, i2, 21, 0, 0, false, false, ek5Var.getResourceProvider());
            bm5Var.setText(fj6.M0(ek5Var.R ? 2131752042 : 2131752041, null));
            kdbVar = bm5Var;
        } else {
            kdb kdbVar2 = new kdb(this.c, 3);
            ane.h(yle.X5, null, kdbVar2);
            kdbVar = kdbVar2;
        }
        kdbVar.setLayoutParams(new oh9(-1, -2));
        return new mg9(kdbVar);
    }
}
