// default package

import android.content.Context;
import android.text.SpannableString;
import android.text.TextUtils;
import android.view.ViewGroup;
import java.util.ArrayList;
import java.util.Locale;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final class jk5 extends ai9 {
    public final Context c;
    public ArrayList d = new ArrayList();
    public ArrayList e = new ArrayList();
    public ek5 f;
    public String h;
    public int n;
    public final /* synthetic */ kk5 r;

    public jk5(kk5 kk5Var, Context context) {
        this.r = kk5Var;
        this.c = context;
        C(true);
    }

    @Override // ai9
    public final boolean D(cj9 cj9Var) {
        return d(cj9Var.b()) == 0;
    }

    public final void E(String str) {
        kk5 kk5Var = this.r;
        if (kk5Var.O) {
            boolean isEmpty = TextUtils.isEmpty(str);
            bi9 bi9Var = kk5Var.d;
            if (isEmpty) {
                bi9Var.setBackground(null);
            } else {
                r1c.h(p0c.X5, kk5Var.getResourceProvider(), bi9Var);
            }
        }
        if (this.n != 0) {
            kk5Var.getConnectionsManager().cancelRequest(this.n, true);
            this.n = 0;
        }
        ek5 ek5Var = this.f;
        if (ek5Var != null) {
            bm.r(ek5Var);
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
        teb tebVar = kk5Var.b;
        if (isEmpty2) {
            tebVar.setVisibility(8);
            kk5Var.b.e(false, true);
            return;
        }
        int visibility = tebVar.getVisibility();
        teb tebVar2 = kk5Var.b;
        if (visibility != 0) {
            tebVar2.setVisibility(0);
            kk5Var.b.e(true, false);
        } else {
            tebVar2.e(true, true);
        }
        ek5 ek5Var2 = new ek5(this, str, (byte) 3);
        this.f = ek5Var2;
        bm.h3(ek5Var2, 300L);
    }

    @Override // gi9
    public final int b() {
        return this.e.size() + this.d.size() + (!this.e.isEmpty() ? 1 : 0);
    }

    @Override // gi9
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

    @Override // gi9
    public final int d(int i) {
        return this.d.size() == i ? 1 : 0;
    }

    @Override // gi9
    public final void t(cj9 cj9Var, int i) {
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
        lfb lfbVar = (lfb) cj9Var.a;
        TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) arrayList.get(i);
        lfbVar.d(tL_messages_stickerSet, i != arrayList.size() - 1, !z);
        String str = this.h;
        String lowerCase = str != null ? str.toLowerCase(Locale.ROOT) : "";
        kk5 kk5Var = this.r;
        k0c resourceProvider = kk5Var.getResourceProvider();
        TLRPC.StickerSet stickerSet = tL_messages_stickerSet.set;
        String str2 = stickerSet.title;
        Locale locale = Locale.ROOT;
        int indexOf = str2.toLowerCase(locale).indexOf(lowerCase);
        if (indexOf != -1) {
            SpannableString spannableString = new SpannableString(stickerSet.title);
            spannableString.setSpan(new fs4(p0c.k6, resourceProvider), indexOf, lowerCase.length() + indexOf, 0);
            lfbVar.b.setText(spannableString);
        }
        int indexOf2 = stickerSet.short_name.toLowerCase(locale).indexOf(lowerCase);
        if (indexOf2 != -1) {
            String str3 = stickerSet.emojis ? "t.me/addemoji/" : "t.me/addstickers/";
            int length = str3.length() + indexOf2;
            SpannableString spannableString2 = new SpannableString(str3 + stickerSet.short_name);
            spannableString2.setSpan(new fs4(p0c.k6, resourceProvider), length, lowerCase.length() + length, 0);
            lfbVar.c.setText(spannableString2);
        }
        TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = kk5Var.r;
        lfbVar.b(tL_messages_stickerSet.set.id == (tL_messages_stickerSet2 != null ? tL_messages_stickerSet2.set.id : kk5Var.d0(kk5Var.w) != null ? kk5Var.d0(kk5Var.w).id : 0L), false);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // gi9
    public final cj9 x(ViewGroup viewGroup, int i) {
        lfb lfbVar;
        if (i != 0) {
            int i2 = p0c.v6;
            kk5 kk5Var = this.r;
            jm5 jm5Var = new jm5(this.c, i2, 21, 0, 0, false, false, kk5Var.getResourceProvider());
            jm5Var.setText(wi6.M0(kk5Var.O ? 2131752075 : 2131752074, null));
            lfbVar = jm5Var;
        } else {
            lfb lfbVar2 = new lfb(this.c, 3);
            r1c.h(p0c.X5, null, lfbVar2);
            lfbVar = lfbVar2;
        }
        lfbVar.setLayoutParams(new oi9(-1, -2));
        return new lh9(lfbVar);
    }
}
