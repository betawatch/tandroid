// default package

import android.content.Context;
import android.text.SpannableString;
import android.text.TextUtils;
import android.view.ViewGroup;
import java.util.ArrayList;
import java.util.Locale;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class ke5 extends k99 {
    public final Context c;
    public ArrayList d = new ArrayList();
    public ArrayList e = new ArrayList();
    public pf4 f;
    public String h;
    public int n;
    public final /* synthetic */ le5 r;

    public ke5(le5 le5Var, Context context) {
        this.r = le5Var;
        this.c = context;
        C(true);
    }

    @Override // k99
    public final boolean D(na9 na9Var) {
        return d(na9Var.b()) == 0;
    }

    public final void E(String str) {
        le5 le5Var = this.r;
        if (le5Var.O) {
            boolean isEmpty = TextUtils.isEmpty(str);
            l99 l99Var = le5Var.d;
            if (isEmpty) {
                l99Var.setBackground(null);
            } else {
                nrb.h(pqb.d6, le5Var.getResourceProvider(), l99Var);
            }
        }
        if (this.n != 0) {
            le5Var.getConnectionsManager().cancelRequest(this.n, true);
            this.n = 0;
        }
        pf4 pf4Var = this.f;
        if (pf4Var != null) {
            gl.r(pf4Var);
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
        o5b o5bVar = le5Var.b;
        if (isEmpty2) {
            o5bVar.setVisibility(8);
            le5Var.b.e(false, true);
            return;
        }
        int visibility = o5bVar.getVisibility();
        o5b o5bVar2 = le5Var.b;
        if (visibility != 0) {
            o5bVar2.setVisibility(0);
            le5Var.b.e(true, false);
        } else {
            o5bVar2.e(true, true);
        }
        pf4 pf4Var2 = new pf4(this, str, (byte) 28);
        this.f = pf4Var2;
        gl.e3(pf4Var2, 300L);
    }

    @Override // r99
    public final int b() {
        return this.e.size() + this.d.size() + (!this.e.isEmpty() ? 1 : 0);
    }

    @Override // r99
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

    @Override // r99
    public final int d(int i) {
        return this.d.size() == i ? 1 : 0;
    }

    @Override // r99
    public final void t(na9 na9Var, int i) {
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
        f6b f6bVar = (f6b) na9Var.a;
        TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) arrayList.get(i);
        f6bVar.d(tL_messages_stickerSet, i != arrayList.size() - 1, !z);
        String str = this.h;
        String lowerCase = str != null ? str.toLowerCase(Locale.ROOT) : "";
        le5 le5Var = this.r;
        kqb resourceProvider = le5Var.getResourceProvider();
        TLRPC.StickerSet stickerSet = tL_messages_stickerSet.set;
        String str2 = stickerSet.title;
        Locale locale = Locale.ROOT;
        int indexOf = str2.toLowerCase(locale).indexOf(lowerCase);
        if (indexOf != -1) {
            SpannableString spannableString = new SpannableString(stickerSet.title);
            spannableString.setSpan(new fp4(pqb.q6, resourceProvider), indexOf, lowerCase.length() + indexOf, 0);
            f6bVar.b.setText(spannableString);
        }
        int indexOf2 = stickerSet.short_name.toLowerCase(locale).indexOf(lowerCase);
        if (indexOf2 != -1) {
            String str3 = stickerSet.emojis ? "t.me/addemoji/" : "t.me/addstickers/";
            int length = str3.length() + indexOf2;
            SpannableString spannableString2 = new SpannableString(str3 + stickerSet.short_name);
            spannableString2.setSpan(new fp4(pqb.q6, resourceProvider), length, lowerCase.length() + length, 0);
            f6bVar.c.setText(spannableString2);
        }
        TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = le5Var.r;
        f6bVar.b(tL_messages_stickerSet.set.id == (tL_messages_stickerSet2 != null ? tL_messages_stickerSet2.set.id : le5Var.b0(le5Var.w) != null ? le5Var.b0(le5Var.w).id : 0L), false);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // r99
    public final na9 x(ViewGroup viewGroup, int i) {
        f6b f6bVar;
        if (i != 0) {
            int i2 = pqb.B6;
            le5 le5Var = this.r;
            kg5 kg5Var = new kg5(this.c, i2, 21, 0, 0, false, false, le5Var.getResourceProvider());
            kg5Var.setText(sc6.M0(le5Var.O ? 2131752076 : 2131752075, null));
            f6bVar = kg5Var;
        } else {
            f6b f6bVar2 = new f6b(this.c, 3);
            nrb.h(pqb.d6, null, f6bVar2);
            f6bVar = f6bVar2;
        }
        f6bVar.setLayoutParams(new z99(-1, -2));
        return new v89(f6bVar);
    }
}
