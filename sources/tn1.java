// default package

import android.app.Activity;
import android.text.SpannableStringBuilder;
import java.util.ArrayList;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class tn1 implements qic {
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
    @Override // qic
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(Object obj) {
        stb stbVar;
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
                    String M0 = pf6.M0(2131746005, null);
                    int i2 = ne2.p0(bw1Var.e) ? 2131746009 : 2131746010;
                    long j = this.b;
                    SpannableStringBuilder T2 = ol.T2(pf6.a0(null, null, i2, uh3.s(j)));
                    String H = l.longValue() > 0 ? pf6.H(',', "RemoveMessageFeeRefund", (int) l.longValue()) : null;
                    String M02 = pf6.M0(2131751774, null);
                    go1 go1Var = new go1(pr1Var, j, this.c, l, (byte) 1);
                    stbVar = ((e) bw1Var).resourceProvider;
                    qj.f0(parentActivity, M0, T2, H, M02, go1Var, stbVar, true);
                    break;
                }
                break;
            default:
                pza pzaVar = (pza) obj2;
                ArrayList arrayList = (ArrayList) obj;
                nm nmVar = pzaVar.F;
                if (this.b == this.c) {
                    pzaVar.e0 = arrayList;
                    nmVar.animate().alpha(pzaVar.s ? 0.0f : pzaVar.e0 != null ? 1.0f : 0.25f).setInterpolator(j63.h).setDuration(420L).start();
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
                                spannableStringBuilder.append((CharSequence) ol.F2(pf6.M0(2131749692, null), false, ol.M(1.0f), ol.M(1.0f)));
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
                    spannableStringBuilder.append((CharSequence) ol.F2(pf6.M0(2131749692, null), false, ol.M(1.0f), ol.M(1.0f)));
                    nmVar.setText(spannableStringBuilder);
                }
                break;
        }
    }
}
