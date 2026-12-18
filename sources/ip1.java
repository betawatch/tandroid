// default package

import android.app.Activity;
import android.text.SpannableStringBuilder;
import java.util.ArrayList;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ip1 implements yvc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ long b;
    public final /* synthetic */ long c;
    public final /* synthetic */ Object d;

    public /* synthetic */ ip1(Object obj, long j, long j2, byte b) {
        this.a = b;
        this.d = obj;
        this.b = j;
        this.c = j2;
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0086 A[LOOP:1: B:19:0x0082->B:21:0x0086, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:25:0x00ba  */
    @Override // yvc
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(Object obj) {
        f6c f6cVar;
        SpannableStringBuilder spannableStringBuilder;
        int size;
        int i;
        byte b = this.a;
        Object obj2 = this.d;
        switch (b) {
            case 0:
                ((zw1) obj2).X9(this.b, this.c, (Long) obj);
                break;
            case 1:
                qs1 qs1Var = (qs1) obj2;
                Long l = (Long) obj;
                zw1 zw1Var = qs1Var.b;
                if (zw1Var.getParentActivity() != null) {
                    Activity parentActivity = zw1Var.getParentActivity();
                    String M0 = on6.M0(2131745897, null);
                    int i2 = dg2.p0(zw1Var.e) ? 2131745901 : 2131745902;
                    long j = this.b;
                    SpannableStringBuilder V2 = cm.V2(on6.a0(null, null, i2, gl3.s(j)));
                    String H = l.longValue() > 0 ? on6.H(',', "RemoveMessageFeeRefund", (int) l.longValue()) : null;
                    String M02 = on6.M0(2131751776, null);
                    xp1 xp1Var = new xp1(qs1Var, j, this.c, l, (byte) 1);
                    f6cVar = ((e) zw1Var).resourceProvider;
                    ek.f0(parentActivity, M0, V2, H, M02, xp1Var, f6cVar, true);
                    break;
                }
                break;
            default:
                obb obbVar = (obb) obj2;
                ArrayList arrayList = (ArrayList) obj;
                bn bnVar = obbVar.I;
                if (this.b == this.c) {
                    obbVar.h0 = arrayList;
                    bnVar.animate().alpha(obbVar.s ? 0.0f : obbVar.h0 != null ? 1.0f : 0.25f).setInterpolator(i83.h).setDuration(420L).start();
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
                                    spannableStringBuilder.setSpan(new cn(((TL_stars.starGiftAttributeModel) obj3).document, bnVar.getPaint().getFontMetricsInt()), spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 33);
                                    spannableStringBuilder.append((CharSequence) " ");
                                }
                                if (spannableStringBuilder.length() > 0) {
                                    spannableStringBuilder.append((CharSequence) " ");
                                }
                                spannableStringBuilder.append((CharSequence) cm.H2(on6.M0(2131749664, null), false, cm.M(1.0f), cm.M(1.0f)));
                                bnVar.setText(spannableStringBuilder);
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
                    spannableStringBuilder.append((CharSequence) cm.H2(on6.M0(2131749664, null), false, cm.M(1.0f), cm.M(1.0f)));
                    bnVar.setText(spannableStringBuilder);
                }
                break;
        }
    }
}
