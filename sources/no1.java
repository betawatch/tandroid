// default package

import android.app.Activity;
import android.text.SpannableStringBuilder;
import java.util.ArrayList;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class no1 implements zmc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ long b;
    public final /* synthetic */ long c;
    public final /* synthetic */ Object d;

    public /* synthetic */ no1(Object obj, long j, long j2, byte b) {
        this.a = b;
        this.d = obj;
        this.b = j;
        this.c = j2;
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0086 A[LOOP:1: B:19:0x0082->B:21:0x0086, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:25:0x00ba  */
    @Override // zmc
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(Object obj) {
        ayb aybVar;
        SpannableStringBuilder spannableStringBuilder;
        int size;
        int i;
        byte b = this.a;
        Object obj2 = this.d;
        switch (b) {
            case 0:
                ((gw1) obj2).Q9(this.b, this.c, (Long) obj);
                break;
            case 1:
                wr1 wr1Var = (wr1) obj2;
                Long l = (Long) obj;
                gw1 gw1Var = wr1Var.b;
                if (gw1Var.getParentActivity() != null) {
                    Activity parentActivity = gw1Var.getParentActivity();
                    String M0 = ii6.M0(2131745933, null);
                    int i2 = bf2.p0(gw1Var.e) ? 2131745937 : 2131745938;
                    long j = this.b;
                    SpannableStringBuilder V2 = bm.V2(ii6.a0(null, null, i2, si3.s(j)));
                    String H = l.longValue() > 0 ? ii6.H(',', "RemoveMessageFeeRefund", (int) l.longValue()) : null;
                    String M02 = ii6.M0(2131751776, null);
                    ep1 ep1Var = new ep1(wr1Var, j, this.c, l, (byte) 1);
                    aybVar = ((e) gw1Var).resourceProvider;
                    dk.f0(parentActivity, M0, V2, H, M02, ep1Var, aybVar, true);
                    break;
                }
                break;
            default:
                r3b r3bVar = (r3b) obj2;
                ArrayList arrayList = (ArrayList) obj;
                an anVar = r3bVar.F;
                if (this.b == this.c) {
                    r3bVar.e0 = arrayList;
                    anVar.animate().alpha(r3bVar.s ? 0.0f : r3bVar.e0 != null ? 1.0f : 0.25f).setInterpolator(f73.h).setDuration(420L).start();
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
                                    spannableStringBuilder.setSpan(new bn(((TL_stars.starGiftAttributeModel) obj3).document, anVar.getPaint().getFontMetricsInt()), spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 33);
                                    spannableStringBuilder.append((CharSequence) " ");
                                }
                                if (spannableStringBuilder.length() > 0) {
                                    spannableStringBuilder.append((CharSequence) " ");
                                }
                                spannableStringBuilder.append((CharSequence) bm.H2(ii6.M0(2131749688, null), false, bm.M(1.0f), bm.M(1.0f)));
                                anVar.setText(spannableStringBuilder);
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
                    spannableStringBuilder.append((CharSequence) bm.H2(ii6.M0(2131749688, null), false, bm.M(1.0f), bm.M(1.0f)));
                    anVar.setText(spannableStringBuilder);
                }
                break;
        }
    }
}
