// default package

import android.content.Context;
import android.text.SpannableString;
import android.text.TextUtils;
import android.view.ViewGroup;
import java.util.ArrayList;
import java.util.Locale;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final class hh5 extends lc9 {
    public final Context c;
    public ArrayList d = new ArrayList();
    public ArrayList e = new ArrayList();
    public ji4 f;
    public String h;
    public int n;
    public final /* synthetic */ ih5 r;

    public hh5(ih5 ih5Var, Context context) {
        this.r = ih5Var;
        this.c = context;
        C(true);
    }

    @Override // lc9
    public final boolean D(pd9 pd9Var) {
        return d(pd9Var.b()) == 0;
    }

    public final void E(String str) {
        ih5 ih5Var = this.r;
        if (ih5Var.O) {
            boolean isEmpty = TextUtils.isEmpty(str);
            mc9 mc9Var = ih5Var.d;
            if (isEmpty) {
                mc9Var.setBackground(null);
            } else {
                uub.h(wtb.d6, ih5Var.getResourceProvider(), mc9Var);
            }
        }
        if (this.n != 0) {
            ih5Var.getConnectionsManager().cancelRequest(this.n, true);
            this.n = 0;
        }
        ji4 ji4Var = this.f;
        if (ji4Var != null) {
            pl.r(ji4Var);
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
        t8b t8bVar = ih5Var.b;
        if (isEmpty2) {
            t8bVar.setVisibility(8);
            ih5Var.b.e(false, true);
            return;
        }
        int visibility = t8bVar.getVisibility();
        t8b t8bVar2 = ih5Var.b;
        if (visibility != 0) {
            t8bVar2.setVisibility(0);
            ih5Var.b.e(true, false);
        } else {
            t8bVar2.e(true, true);
        }
        ji4 ji4Var2 = new ji4(this, str, (byte) 28);
        this.f = ji4Var2;
        pl.f3(ji4Var2, 300L);
    }

    @Override // sc9
    public final int b() {
        return this.e.size() + this.d.size() + (!this.e.isEmpty() ? 1 : 0);
    }

    @Override // sc9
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

    @Override // sc9
    public final int d(int i) {
        return this.d.size() == i ? 1 : 0;
    }

    @Override // sc9
    public final void t(pd9 pd9Var, int i) {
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
        k9b k9bVar = (k9b) pd9Var.a;
        TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) arrayList.get(i);
        k9bVar.d(tL_messages_stickerSet, i != arrayList.size() - 1, !z);
        String str = this.h;
        String lowerCase = str != null ? str.toLowerCase(Locale.ROOT) : "";
        ih5 ih5Var = this.r;
        stb resourceProvider = ih5Var.getResourceProvider();
        TLRPC.StickerSet stickerSet = tL_messages_stickerSet.set;
        String str2 = stickerSet.title;
        Locale locale = Locale.ROOT;
        int indexOf = str2.toLowerCase(locale).indexOf(lowerCase);
        if (indexOf != -1) {
            SpannableString spannableString = new SpannableString(stickerSet.title);
            spannableString.setSpan(new br4(wtb.q6, resourceProvider), indexOf, lowerCase.length() + indexOf, 0);
            k9bVar.b.setText(spannableString);
        }
        int indexOf2 = stickerSet.short_name.toLowerCase(locale).indexOf(lowerCase);
        if (indexOf2 != -1) {
            String str3 = stickerSet.emojis ? "t.me/addemoji/" : "t.me/addstickers/";
            int length = str3.length() + indexOf2;
            SpannableString spannableString2 = new SpannableString(str3 + stickerSet.short_name);
            spannableString2.setSpan(new br4(wtb.q6, resourceProvider), length, lowerCase.length() + length, 0);
            k9bVar.c.setText(spannableString2);
        }
        TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = ih5Var.r;
        k9bVar.b(tL_messages_stickerSet.set.id == (tL_messages_stickerSet2 != null ? tL_messages_stickerSet2.set.id : ih5Var.d0(ih5Var.w) != null ? ih5Var.d0(ih5Var.w).id : 0L), false);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // sc9
    public final pd9 x(ViewGroup viewGroup, int i) {
        k9b k9bVar;
        if (i != 0) {
            int i2 = wtb.B6;
            ih5 ih5Var = this.r;
            hj5 hj5Var = new hj5(this.c, i2, 21, 0, 0, false, false, ih5Var.getResourceProvider());
            hj5Var.setText(qf6.M0(ih5Var.O ? 2131752076 : 2131752075, null));
            k9bVar = hj5Var;
        } else {
            k9b k9bVar2 = new k9b(this.c, 3);
            uub.h(wtb.d6, null, k9bVar2);
            k9bVar = k9bVar2;
        }
        k9bVar.setLayoutParams(new bd9(-1, -2));
        return new wb9(k9bVar);
    }
}
