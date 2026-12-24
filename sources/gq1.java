// default package

import android.app.Activity;
import android.text.SpannableStringBuilder;
import java.util.ArrayList;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final /* synthetic */ class gq1 implements kyc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ long b;
    public final /* synthetic */ long c;
    public final /* synthetic */ Object d;

    public /* synthetic */ gq1(Object obj, long j, long j2, byte b) {
        this.a = b;
        this.d = obj;
        this.b = j;
        this.c = j2;
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0086 A[LOOP:1: B:19:0x0082->B:21:0x0086, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:25:0x00ba  */
    @Override // kyc
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(Object obj) {
        h8c h8cVar;
        SpannableStringBuilder spannableStringBuilder;
        int size;
        int i;
        byte b = this.a;
        Object obj2 = this.d;
        switch (b) {
            case 0:
                ((yx1) obj2).aa(this.b, this.c, (Long) obj);
                break;
            case 1:
                ot1 ot1Var = (ot1) obj2;
                Long l = (Long) obj;
                yx1 yx1Var = ot1Var.b;
                if (yx1Var.getParentActivity() != null) {
                    Activity parentActivity = yx1Var.getParentActivity();
                    String M0 = xo6.M0(2131745852, null);
                    int i2 = hh2.p0(yx1Var.e) ? 2131745856 : 2131745857;
                    long j = this.b;
                    SpannableStringBuilder W2 = cn.W2(xo6.a0(null, null, i2, km3.s(j)));
                    String H = l.longValue() > 0 ? xo6.H(',', "RemoveMessageFeeRefund", (int) l.longValue()) : null;
                    String M02 = xo6.M0(2131751740, null);
                    uq1 uq1Var = new uq1(ot1Var, j, this.c, l, (byte) 1);
                    h8cVar = ((e) yx1Var).resourceProvider;
                    el.f0(parentActivity, M0, W2, H, M02, uq1Var, h8cVar, true);
                    break;
                }
                break;
            default:
                ldb ldbVar = (ldb) obj2;
                ArrayList arrayList = (ArrayList) obj;
                bo boVar = ldbVar.I;
                if (this.b == this.c) {
                    ldbVar.h0 = arrayList;
                    boVar.animate().alpha(ldbVar.s ? 0.0f : ldbVar.h0 != null ? 1.0f : 0.25f).setInterpolator(m93.h).setDuration(420L).start();
                    ArrayList arrayList2 = new ArrayList();
                    for (int i3 = 0; i3 < arrayList.size(); i3++) {
                        if ((arrayList.get(i3) instanceof TL_stars.starGiftAttributeModel) && !(((TL_stars.StarGiftAttribute) arrayList.get(i3)).rarity instanceof TL_stars.TL_starGiftAttributeRarity)) {
                            arrayList2.add((TL_stars.starGiftAttributeModel) arrayList.get(i3));
                            if (arrayList2.size() >= 3) {
                                spannableStringBuilder = new SpannableStringBuilder();
                                size = arrayList2.size();
                                i = 0;
                                while (i < size) {
                                    Object obj3 = arrayList2.get(i);
                                    i++;
                                    spannableStringBuilder.append((CharSequence) "x");
                                    spannableStringBuilder.setSpan(new co(((TL_stars.starGiftAttributeModel) obj3).document, boVar.getPaint().getFontMetricsInt()), spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 33);
                                    spannableStringBuilder.append((CharSequence) " ");
                                }
                                if (spannableStringBuilder.length() > 0) {
                                    spannableStringBuilder.append((CharSequence) " ");
                                }
                                spannableStringBuilder.append((CharSequence) cn.I2(xo6.M0(2131749618, null), false, cn.M(1.0f), cn.M(1.0f)));
                                boVar.setText(spannableStringBuilder);
                                break;
                            }
                        }
                    }
                    spannableStringBuilder = new SpannableStringBuilder();
                    size = arrayList2.size();
                    i = 0;
                    while (i < size) {
                    }
                    if (spannableStringBuilder.length() > 0) {
                    }
                    spannableStringBuilder.append((CharSequence) cn.I2(xo6.M0(2131749618, null), false, cn.M(1.0f), cn.M(1.0f)));
                    boVar.setText(spannableStringBuilder);
                }
                break;
        }
    }
}
