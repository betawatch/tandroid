// default package

import android.content.Context;
import android.text.SpannableString;
import android.text.TextUtils;
import android.view.ViewGroup;
import java.util.ArrayList;
import java.util.Locale;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class fh5 extends kc9 {
    public final Context c;
    public ArrayList d = new ArrayList();
    public ArrayList e = new ArrayList();
    public ii4 f;
    public String h;
    public int n;
    public final /* synthetic */ gh5 r;

    public fh5(gh5 gh5Var, Context context) {
        this.r = gh5Var;
        this.c = context;
        C(true);
    }

    @Override // kc9
    public final boolean D(od9 od9Var) {
        return d(od9Var.b()) == 0;
    }

    public final void E(String str) {
        gh5 gh5Var = this.r;
        if (gh5Var.O) {
            boolean isEmpty = TextUtils.isEmpty(str);
            lc9 lc9Var = gh5Var.d;
            if (isEmpty) {
                lc9Var.setBackground(null);
            } else {
                uub.h(wtb.d6, gh5Var.getResourceProvider(), lc9Var);
            }
        }
        if (this.n != 0) {
            gh5Var.getConnectionsManager().cancelRequest(this.n, true);
            this.n = 0;
        }
        ii4 ii4Var = this.f;
        if (ii4Var != null) {
            ol.r(ii4Var);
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
        s8b s8bVar = gh5Var.b;
        if (isEmpty2) {
            s8bVar.setVisibility(8);
            gh5Var.b.e(false, true);
            return;
        }
        int visibility = s8bVar.getVisibility();
        s8b s8bVar2 = gh5Var.b;
        if (visibility != 0) {
            s8bVar2.setVisibility(0);
            gh5Var.b.e(true, false);
        } else {
            s8bVar2.e(true, true);
        }
        ii4 ii4Var2 = new ii4(this, str, (byte) 28);
        this.f = ii4Var2;
        ol.e3(ii4Var2, 300L);
    }

    @Override // rc9
    public final int b() {
        return this.e.size() + this.d.size() + (!this.e.isEmpty() ? 1 : 0);
    }

    @Override // rc9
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

    @Override // rc9
    public final int d(int i) {
        return this.d.size() == i ? 1 : 0;
    }

    @Override // rc9
    public final void t(od9 od9Var, int i) {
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
        j9b j9bVar = (j9b) od9Var.a;
        TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) arrayList.get(i);
        j9bVar.d(tL_messages_stickerSet, i != arrayList.size() - 1, !z);
        String str = this.h;
        String lowerCase = str != null ? str.toLowerCase(Locale.ROOT) : "";
        gh5 gh5Var = this.r;
        rtb resourceProvider = gh5Var.getResourceProvider();
        TLRPC.StickerSet stickerSet = tL_messages_stickerSet.set;
        String str2 = stickerSet.title;
        Locale locale = Locale.ROOT;
        int indexOf = str2.toLowerCase(locale).indexOf(lowerCase);
        if (indexOf != -1) {
            SpannableString spannableString = new SpannableString(stickerSet.title);
            spannableString.setSpan(new zq4(wtb.q6, resourceProvider), indexOf, lowerCase.length() + indexOf, 0);
            j9bVar.b.setText(spannableString);
        }
        int indexOf2 = stickerSet.short_name.toLowerCase(locale).indexOf(lowerCase);
        if (indexOf2 != -1) {
            String str3 = stickerSet.emojis ? "t.me/addemoji/" : "t.me/addstickers/";
            int length = str3.length() + indexOf2;
            SpannableString spannableString2 = new SpannableString(str3 + stickerSet.short_name);
            spannableString2.setSpan(new zq4(wtb.q6, resourceProvider), length, lowerCase.length() + length, 0);
            j9bVar.c.setText(spannableString2);
        }
        TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = gh5Var.r;
        j9bVar.b(tL_messages_stickerSet.set.id == (tL_messages_stickerSet2 != null ? tL_messages_stickerSet2.set.id : gh5Var.d0(gh5Var.w) != null ? gh5Var.d0(gh5Var.w).id : 0L), false);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // rc9
    public final od9 x(ViewGroup viewGroup, int i) {
        j9b j9bVar;
        if (i != 0) {
            int i2 = wtb.B6;
            gh5 gh5Var = this.r;
            fj5 fj5Var = new fj5(this.c, i2, 21, 0, 0, false, false, gh5Var.getResourceProvider());
            fj5Var.setText(of6.M0(gh5Var.O ? 2131752076 : 2131752075, null));
            j9bVar = fj5Var;
        } else {
            j9b j9bVar2 = new j9b(this.c, 3);
            uub.h(wtb.d6, null, j9bVar2);
            j9bVar = j9bVar2;
        }
        j9bVar.setLayoutParams(new ad9(-1, -2));
        return new vb9(j9bVar);
    }
}
