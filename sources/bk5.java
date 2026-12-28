// default package

import android.content.Context;
import android.text.SpannableString;
import android.text.TextUtils;
import android.view.ViewGroup;
import java.util.ArrayList;
import java.util.Locale;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class bk5 extends jf9 {
    public final Context c;
    public ArrayList d = new ArrayList();
    public ArrayList e = new ArrayList();
    public va5 f;
    public String h;
    public int n;
    public final /* synthetic */ ck5 r;

    public bk5(ck5 ck5Var, Context context) {
        this.r = ck5Var;
        this.c = context;
        C(true);
    }

    @Override // jf9
    public final boolean D(kg9 kg9Var) {
        return d(kg9Var.b()) == 0;
    }

    public final void E(String str) {
        ck5 ck5Var = this.r;
        if (ck5Var.R) {
            boolean isEmpty = TextUtils.isEmpty(str);
            kf9 kf9Var = ck5Var.d;
            if (isEmpty) {
                kf9Var.setBackground(null);
            } else {
                cke.h(aje.X5, ck5Var.getResourceProvider(), kf9Var);
            }
        }
        if (this.n != 0) {
            ck5Var.getConnectionsManager().cancelRequest(this.n, true);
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
        zab zabVar = ck5Var.b;
        if (isEmpty2) {
            zabVar.setVisibility(8);
            ck5Var.b.e(false, true);
            return;
        }
        int visibility = zabVar.getVisibility();
        zab zabVar2 = ck5Var.b;
        if (visibility != 0) {
            zabVar2.setVisibility(0);
            ck5Var.b.e(true, false);
        } else {
            zabVar2.e(true, true);
        }
        va5 va5Var2 = new va5(this, str, (byte) 11);
        this.f = va5Var2;
        nm.i3(va5Var2, 300L);
    }

    @Override // of9
    public final int b() {
        return this.e.size() + this.d.size() + (!this.e.isEmpty() ? 1 : 0);
    }

    @Override // of9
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

    @Override // of9
    public final int d(int i) {
        return this.d.size() == i ? 1 : 0;
    }

    @Override // of9
    public final void t(kg9 kg9Var, int i) {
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
        rbb rbbVar = (rbb) kg9Var.a;
        TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) arrayList.get(i);
        rbbVar.d(tL_messages_stickerSet, i != arrayList.size() - 1, !z);
        String str = this.h;
        String lowerCase = str != null ? str.toLowerCase(Locale.ROOT) : "";
        ck5 ck5Var = this.r;
        wie resourceProvider = ck5Var.getResourceProvider();
        TLRPC.StickerSet stickerSet = tL_messages_stickerSet.set;
        String str2 = stickerSet.title;
        Locale locale = Locale.ROOT;
        int indexOf = str2.toLowerCase(locale).indexOf(lowerCase);
        if (indexOf != -1) {
            SpannableString spannableString = new SpannableString(stickerSet.title);
            spannableString.setSpan(new at4(aje.k6, resourceProvider), indexOf, lowerCase.length() + indexOf, 0);
            rbbVar.b.setText(spannableString);
        }
        int indexOf2 = stickerSet.short_name.toLowerCase(locale).indexOf(lowerCase);
        if (indexOf2 != -1) {
            String str3 = stickerSet.emojis ? "t.me/addemoji/" : "t.me/addstickers/";
            int length = str3.length() + indexOf2;
            SpannableString spannableString2 = new SpannableString(str3 + stickerSet.short_name);
            spannableString2.setSpan(new at4(aje.k6, resourceProvider), length, lowerCase.length() + length, 0);
            rbbVar.c.setText(spannableString2);
        }
        TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = ck5Var.r;
        rbbVar.b(tL_messages_stickerSet.set.id == (tL_messages_stickerSet2 != null ? tL_messages_stickerSet2.set.id : ck5Var.l0(ck5Var.w) != null ? ck5Var.l0(ck5Var.w).id : 0L), false);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // of9
    public final kg9 x(ViewGroup viewGroup, int i) {
        rbb rbbVar;
        if (i != 0) {
            int i2 = aje.v6;
            ck5 ck5Var = this.r;
            zl5 zl5Var = new zl5(this.c, i2, 21, 0, 0, false, false, ck5Var.getResourceProvider());
            zl5Var.setText(ki6.M0(ck5Var.R ? 2131752042 : 2131752041, null));
            rbbVar = zl5Var;
        } else {
            rbb rbbVar2 = new rbb(this.c, 3);
            cke.h(aje.X5, null, rbbVar2);
            rbbVar = rbbVar2;
        }
        rbbVar.setLayoutParams(new wf9(-1, -2));
        return new ue9(rbbVar);
    }
}
