// default package

import android.app.Activity;
import android.text.SpannableStringBuilder;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class po1 implements d8f {
    public final /* synthetic */ byte a;
    public final /* synthetic */ long b;
    public final /* synthetic */ long c;
    public final /* synthetic */ Object d;

    public /* synthetic */ po1(Object obj, long j, long j2, byte b) {
        this.a = b;
        this.d = obj;
        this.b = j;
        this.c = j2;
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0086 A[LOOP:1: B:19:0x0082->B:21:0x0086, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:25:0x00ba  */
    @Override // d8f
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(Object obj) {
        wie wieVar;
        SpannableStringBuilder spannableStringBuilder;
        int size;
        int i;
        byte b = this.a;
        Object obj2 = this.d;
        switch (b) {
            case 0:
                ((yv1) obj2).ea(this.b, this.c, (Long) obj);
                break;
            case 1:
                vr1 vr1Var = (vr1) obj2;
                Long l = (Long) obj;
                yv1 yv1Var = vr1Var.b;
                if (yv1Var.getParentActivity() != null) {
                    Activity parentActivity = yv1Var.getParentActivity();
                    String M0 = ki6.M0(2131745855, null);
                    int i2 = pe2.p0(yv1Var.e) ? 2131745859 : 2131745860;
                    long j = this.b;
                    SpannableStringBuilder X2 = nm.X2(ki6.a0(null, null, i2, fj3.s(j)));
                    String H = l.longValue() > 0 ? ki6.H(',', "RemoveMessageFeeRefund", (int) l.longValue()) : null;
                    String M02 = ki6.M0(2131751740, null);
                    hp1 hp1Var = new hp1(vr1Var, j, this.c, l, (byte) 1);
                    wieVar = ((e) yv1Var).resourceProvider;
                    qk.f0(parentActivity, M0, X2, H, M02, hp1Var, wieVar, true);
                    break;
                }
                break;
            default:
                b2b b2bVar = (b2b) obj2;
                ArrayList arrayList = (ArrayList) obj;
                mn mnVar = b2bVar.I;
                if (this.b == this.c) {
                    b2bVar.h0 = arrayList;
                    mnVar.animate().alpha(b2bVar.s ? 0.0f : b2bVar.h0 != null ? 1.0f : 0.25f).setInterpolator(h63.h).setDuration(420L).start();
                    ArrayList arrayList2 = new ArrayList();
                    for (int i3 = 0; i3 < arrayList.size(); i3++) {
                        if ((arrayList.get(i3) instanceof tpc) && !(((fpc) arrayList.get(i3)).rarity instanceof mpc)) {
                            arrayList2.add((tpc) arrayList.get(i3));
                            if (arrayList2.size() >= 3) {
                                spannableStringBuilder = new SpannableStringBuilder();
                                size = arrayList2.size();
                                i = 0;
                                while (i < size) {
                                    Object obj3 = arrayList2.get(i);
                                    i++;
                                    spannableStringBuilder.append((CharSequence) "x");
                                    spannableStringBuilder.setSpan(new nn(((tpc) obj3).document, mnVar.getPaint().getFontMetricsInt()), spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 33);
                                    spannableStringBuilder.append((CharSequence) " ");
                                }
                                if (spannableStringBuilder.length() > 0) {
                                    spannableStringBuilder.append((CharSequence) " ");
                                }
                                spannableStringBuilder.append((CharSequence) nm.J2(ki6.M0(2131749617, null), false, nm.M(1.0f), nm.M(1.0f)));
                                mnVar.setText(spannableStringBuilder);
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
                    spannableStringBuilder.append((CharSequence) nm.J2(ki6.M0(2131749617, null), false, nm.M(1.0f), nm.M(1.0f)));
                    mnVar.setText(spannableStringBuilder);
                }
                break;
        }
    }
}
