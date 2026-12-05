// default package

import android.content.Context;
import android.text.SpannableString;
import android.text.TextUtils;
import android.view.ViewGroup;
import java.util.ArrayList;
import java.util.Locale;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class ph5 extends sd9 {
    public final Context c;
    public ArrayList d = new ArrayList();
    public ArrayList e = new ArrayList();
    public oh5 f;
    public String h;
    public int n;
    public final /* synthetic */ qh5 r;

    public ph5(qh5 qh5Var, Context context) {
        this.r = qh5Var;
        this.c = context;
        C(true);
    }

    @Override // sd9
    public final boolean D(ue9 ue9Var) {
        return d(ue9Var.b()) == 0;
    }

    public final void E(String str) {
        qh5 qh5Var = this.r;
        if (qh5Var.O) {
            boolean isEmpty = TextUtils.isEmpty(str);
            td9 td9Var = qh5Var.d;
            if (isEmpty) {
                td9Var.setBackground(null);
            } else {
                jwb.h(lvb.d6, qh5Var.getResourceProvider(), td9Var);
            }
        }
        if (this.n != 0) {
            qh5Var.getConnectionsManager().cancelRequest(this.n, true);
            this.n = 0;
        }
        oh5 oh5Var = this.f;
        if (oh5Var != null) {
            pl.r(oh5Var);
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
        gab gabVar = qh5Var.b;
        if (isEmpty2) {
            gabVar.setVisibility(8);
            qh5Var.b.e(false, true);
            return;
        }
        int visibility = gabVar.getVisibility();
        gab gabVar2 = qh5Var.b;
        if (visibility != 0) {
            gabVar2.setVisibility(0);
            qh5Var.b.e(true, false);
        } else {
            gabVar2.e(true, true);
        }
        oh5 oh5Var2 = new oh5(this, str, (byte) 0);
        this.f = oh5Var2;
        pl.f3(oh5Var2, 300L);
    }

    @Override // yd9
    public final int b() {
        return this.e.size() + this.d.size() + (!this.e.isEmpty() ? 1 : 0);
    }

    @Override // yd9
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

    @Override // yd9
    public final int d(int i) {
        return this.d.size() == i ? 1 : 0;
    }

    @Override // yd9
    public final void t(ue9 ue9Var, int i) {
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
        xab xabVar = (xab) ue9Var.a;
        TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) arrayList.get(i);
        xabVar.d(tL_messages_stickerSet, i != arrayList.size() - 1, !z);
        String str = this.h;
        String lowerCase = str != null ? str.toLowerCase(Locale.ROOT) : "";
        qh5 qh5Var = this.r;
        hvb resourceProvider = qh5Var.getResourceProvider();
        TLRPC.StickerSet stickerSet = tL_messages_stickerSet.set;
        String str2 = stickerSet.title;
        Locale locale = Locale.ROOT;
        int indexOf = str2.toLowerCase(locale).indexOf(lowerCase);
        if (indexOf != -1) {
            SpannableString spannableString = new SpannableString(stickerSet.title);
            spannableString.setSpan(new jr4(lvb.q6, resourceProvider), indexOf, lowerCase.length() + indexOf, 0);
            xabVar.b.setText(spannableString);
        }
        int indexOf2 = stickerSet.short_name.toLowerCase(locale).indexOf(lowerCase);
        if (indexOf2 != -1) {
            String str3 = stickerSet.emojis ? "t.me/addemoji/" : "t.me/addstickers/";
            int length = str3.length() + indexOf2;
            SpannableString spannableString2 = new SpannableString(str3 + stickerSet.short_name);
            spannableString2.setSpan(new jr4(lvb.q6, resourceProvider), length, lowerCase.length() + length, 0);
            xabVar.c.setText(spannableString2);
        }
        TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = qh5Var.r;
        xabVar.b(tL_messages_stickerSet.set.id == (tL_messages_stickerSet2 != null ? tL_messages_stickerSet2.set.id : qh5Var.d0(qh5Var.w) != null ? qh5Var.d0(qh5Var.w).id : 0L), false);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // yd9
    public final ue9 x(ViewGroup viewGroup, int i) {
        xab xabVar;
        if (i != 0) {
            int i2 = lvb.B6;
            qh5 qh5Var = this.r;
            pj5 pj5Var = new pj5(this.c, i2, 21, 0, 0, false, false, qh5Var.getResourceProvider());
            pj5Var.setText(ag6.M0(qh5Var.O ? 2131752076 : 2131752075, null));
            xabVar = pj5Var;
        } else {
            xab xabVar2 = new xab(this.c, 3);
            jwb.h(lvb.d6, null, xabVar2);
            xabVar = xabVar2;
        }
        xabVar.setLayoutParams(new ge9(-1, -2));
        return new dd9(xabVar);
    }
}
