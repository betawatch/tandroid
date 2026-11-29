// default package

import android.app.Activity;
import android.text.SpannableStringBuilder;
import java.util.ArrayList;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final /* synthetic */ class sn1 implements rfc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ long b;
    public final /* synthetic */ long c;
    public final /* synthetic */ Object d;

    public /* synthetic */ sn1(Object obj, long j, long j2, byte b) {
        this.a = b;
        this.d = obj;
        this.b = j;
        this.c = j2;
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0086 A[LOOP:1: B:19:0x0082->B:21:0x0086, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:25:0x00ba  */
    @Override // rfc
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(Object obj) {
        wqb wqbVar;
        SpannableStringBuilder spannableStringBuilder;
        int size;
        int i;
        byte b = this.a;
        Object obj2 = this.d;
        switch (b) {
            case 0:
                ((zv1) obj2).U9(this.b, this.c, (Long) obj);
                break;
            case 1:
                or1 or1Var = (or1) obj2;
                Long l = (Long) obj;
                zv1 zv1Var = or1Var.b;
                if (zv1Var.getParentActivity() != null) {
                    Activity parentActivity = zv1Var.getParentActivity();
                    String M0 = nd6.M0(2131745986, null);
                    int i2 = de2.p0(zv1Var.e) ? 2131745990 : 2131745991;
                    long j = this.b;
                    SpannableStringBuilder S2 = hm.S2(nd6.a0(null, null, i2, fh3.s(j)));
                    String H = l.longValue() > 0 ? nd6.H(',', "RemoveMessageFeeRefund", (int) l.longValue()) : null;
                    String M02 = nd6.M0(2131751750, null);
                    fo1 fo1Var = new fo1(or1Var, j, this.c, l, (byte) 1);
                    wqbVar = ((e) zv1Var).resourceProvider;
                    jk.f0(parentActivity, M0, S2, H, M02, fo1Var, wqbVar, true);
                    break;
                }
                break;
            default:
                rwa rwaVar = (rwa) obj2;
                ArrayList arrayList = (ArrayList) obj;
                gn gnVar = rwaVar.F;
                if (this.b == this.c) {
                    rwaVar.e0 = arrayList;
                    gnVar.animate().alpha(rwaVar.s ? 0.0f : rwaVar.e0 != null ? 1.0f : 0.25f).setInterpolator(r53.h).setDuration(420L).start();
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
                                    spannableStringBuilder.setSpan(new hn(((TL_stars.starGiftAttributeModel) obj3).document, gnVar.getPaint().getFontMetricsInt()), spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 33);
                                    spannableStringBuilder.append((CharSequence) " ");
                                }
                                if (spannableStringBuilder.length() > 0) {
                                    spannableStringBuilder.append((CharSequence) " ");
                                }
                                spannableStringBuilder.append((CharSequence) hm.E2(nd6.M0(2131749668, null), false, hm.L(1.0f), hm.L(1.0f)));
                                gnVar.setText(spannableStringBuilder);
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
                    spannableStringBuilder.append((CharSequence) hm.E2(nd6.M0(2131749668, null), false, hm.L(1.0f), hm.L(1.0f)));
                    gnVar.setText(spannableStringBuilder);
                }
                break;
        }
    }
}
