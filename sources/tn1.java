// default package

import android.app.Activity;
import android.text.SpannableStringBuilder;
import java.util.ArrayList;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final /* synthetic */ class tn1 implements pic {
    public final /* synthetic */ byte a;
    public final /* synthetic */ long b;
    public final /* synthetic */ long c;
    public final /* synthetic */ Object d;

    public /* synthetic */ tn1(Object obj, long j, long j2, byte b) {
        this.a = b;
        this.d = obj;
        this.b = j;
        this.c = j2;
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0086 A[LOOP:1: B:19:0x0082->B:21:0x0086, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:25:0x00ba  */
    @Override // pic
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(Object obj) {
        rtb rtbVar;
        SpannableStringBuilder spannableStringBuilder;
        int size;
        int i;
        byte b = this.a;
        Object obj2 = this.d;
        switch (b) {
            case 0:
                ((bw1) obj2).T9(this.b, this.c, (Long) obj);
                break;
            case 1:
                pr1 pr1Var = (pr1) obj2;
                Long l = (Long) obj;
                bw1 bw1Var = pr1Var.b;
                if (bw1Var.getParentActivity() != null) {
                    Activity parentActivity = bw1Var.getParentActivity();
                    String M0 = of6.M0(2131746005, null);
                    int i2 = ne2.p0(bw1Var.e) ? 2131746009 : 2131746010;
                    long j = this.b;
                    SpannableStringBuilder T2 = ol.T2(of6.a0(null, null, i2, uh3.s(j)));
                    String H = l.longValue() > 0 ? of6.H(',', "RemoveMessageFeeRefund", (int) l.longValue()) : null;
                    String M02 = of6.M0(2131751774, null);
                    go1 go1Var = new go1(pr1Var, j, this.c, l, (byte) 1);
                    rtbVar = ((e) bw1Var).resourceProvider;
                    qj.f0(parentActivity, M0, T2, H, M02, go1Var, rtbVar, true);
                    break;
                }
                break;
            default:
                oza ozaVar = (oza) obj2;
                ArrayList arrayList = (ArrayList) obj;
                nm nmVar = ozaVar.F;
                if (this.b == this.c) {
                    ozaVar.e0 = arrayList;
                    nmVar.animate().alpha(ozaVar.s ? 0.0f : ozaVar.e0 != null ? 1.0f : 0.25f).setInterpolator(j63.h).setDuration(420L).start();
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
                                    spannableStringBuilder.setSpan(new om(((TL_stars.starGiftAttributeModel) obj3).document, nmVar.getPaint().getFontMetricsInt()), spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 33);
                                    spannableStringBuilder.append((CharSequence) " ");
                                }
                                if (spannableStringBuilder.length() > 0) {
                                    spannableStringBuilder.append((CharSequence) " ");
                                }
                                spannableStringBuilder.append((CharSequence) ol.F2(of6.M0(2131749692, null), false, ol.M(1.0f), ol.M(1.0f)));
                                nmVar.setText(spannableStringBuilder);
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
                    spannableStringBuilder.append((CharSequence) ol.F2(of6.M0(2131749692, null), false, ol.M(1.0f), ol.M(1.0f)));
                    nmVar.setText(spannableStringBuilder);
                }
                break;
        }
    }
}
