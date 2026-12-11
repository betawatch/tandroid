// default package

import android.app.Activity;
import android.text.SpannableStringBuilder;
import java.util.ArrayList;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final /* synthetic */ class oo1 implements xkc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ long b;
    public final /* synthetic */ long c;
    public final /* synthetic */ Object d;

    public /* synthetic */ oo1(Object obj, long j, long j2, byte b) {
        this.a = b;
        this.d = obj;
        this.b = j;
        this.c = j2;
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0086 A[LOOP:1: B:19:0x0082->B:21:0x0086, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:25:0x00ba  */
    @Override // xkc
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(Object obj) {
        ewb ewbVar;
        SpannableStringBuilder spannableStringBuilder;
        int size;
        int i;
        byte b = this.a;
        Object obj2 = this.d;
        switch (b) {
            case 0:
                ((hw1) obj2).U9(this.b, this.c, (Long) obj);
                break;
            case 1:
                yr1 yr1Var = (yr1) obj2;
                Long l = (Long) obj;
                hw1 hw1Var = yr1Var.b;
                if (hw1Var.getParentActivity() != null) {
                    Activity parentActivity = hw1Var.getParentActivity();
                    String M0 = jh6.M0(2131745949, null);
                    int i2 = ve2.p0(hw1Var.e) ? 2131745953 : 2131745954;
                    long j = this.b;
                    SpannableStringBuilder V2 = am.V2(jh6.a0(null, null, i2, fi3.s(j)));
                    String H = l.longValue() > 0 ? jh6.H(',', "RemoveMessageFeeRefund", (int) l.longValue()) : null;
                    String M02 = jh6.M0(2131751776, null);
                    gp1 gp1Var = new gp1(yr1Var, j, this.c, l, (byte) 1);
                    ewbVar = ((e) hw1Var).resourceProvider;
                    ck.f0(parentActivity, M0, V2, H, M02, gp1Var, ewbVar, true);
                    break;
                }
                break;
            default:
                b2b b2bVar = (b2b) obj2;
                ArrayList arrayList = (ArrayList) obj;
                zm zmVar = b2bVar.F;
                if (this.b == this.c) {
                    b2bVar.e0 = arrayList;
                    zmVar.animate().alpha(b2bVar.s ? 0.0f : b2bVar.e0 != null ? 1.0f : 0.25f).setInterpolator(r63.h).setDuration(420L).start();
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
                                    spannableStringBuilder.setSpan(new an(((TL_stars.starGiftAttributeModel) obj3).document, zmVar.getPaint().getFontMetricsInt()), spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 33);
                                    spannableStringBuilder.append((CharSequence) " ");
                                }
                                if (spannableStringBuilder.length() > 0) {
                                    spannableStringBuilder.append((CharSequence) " ");
                                }
                                spannableStringBuilder.append((CharSequence) am.H2(jh6.M0(2131749695, null), false, am.M(1.0f), am.M(1.0f)));
                                zmVar.setText(spannableStringBuilder);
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
                    spannableStringBuilder.append((CharSequence) am.H2(jh6.M0(2131749695, null), false, am.M(1.0f), am.M(1.0f)));
                    zmVar.setText(spannableStringBuilder);
                }
                break;
        }
    }
}
