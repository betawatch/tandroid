// default package

import android.app.Activity;
import android.text.SpannableStringBuilder;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class ro1 implements ubf {
    public final /* synthetic */ byte a;
    public final /* synthetic */ long b;
    public final /* synthetic */ long c;
    public final /* synthetic */ Object d;

    public /* synthetic */ ro1(Object obj, long j, long j2, byte b) {
        this.a = b;
        this.d = obj;
        this.b = j;
        this.c = j2;
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0086 A[LOOP:1: B:19:0x0082->B:21:0x0086, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:25:0x00ba  */
    @Override // ubf
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(Object obj) {
        ule uleVar;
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
                xr1 xr1Var = (xr1) obj2;
                Long l = (Long) obj;
                yv1 yv1Var = xr1Var.b;
                if (yv1Var.getParentActivity() != null) {
                    Activity parentActivity = yv1Var.getParentActivity();
                    String M0 = fj6.M0(2131745822, null);
                    int i2 = qe2.p0(yv1Var.e) ? 2131745826 : 2131745827;
                    long j = this.b;
                    SpannableStringBuilder X2 = nm.X2(fj6.a0(null, null, i2, gj3.s(j)));
                    String H = l.longValue() > 0 ? fj6.H(',', "RemoveMessageFeeRefund", (int) l.longValue()) : null;
                    String M02 = fj6.M0(2131751740, null);
                    ep1 ep1Var = new ep1(xr1Var, j, this.c, l, (byte) 1);
                    uleVar = ((e) yv1Var).resourceProvider;
                    qk.f0(parentActivity, M0, X2, H, M02, ep1Var, uleVar, true);
                    break;
                }
                break;
            default:
                u3b u3bVar = (u3b) obj2;
                ArrayList arrayList = (ArrayList) obj;
                mn mnVar = u3bVar.I;
                if (this.b == this.c) {
                    u3bVar.h0 = arrayList;
                    mnVar.animate().alpha(u3bVar.s ? 0.0f : u3bVar.h0 != null ? 1.0f : 0.25f).setInterpolator(i63.h).setDuration(420L).start();
                    ArrayList arrayList2 = new ArrayList();
                    for (int i3 = 0; i3 < arrayList.size(); i3++) {
                        if ((arrayList.get(i3) instanceof lsc) && !(((xrc) arrayList.get(i3)).rarity instanceof esc)) {
                            arrayList2.add((lsc) arrayList.get(i3));
                            if (arrayList2.size() >= 3) {
                                spannableStringBuilder = new SpannableStringBuilder();
                                size = arrayList2.size();
                                i = 0;
                                while (i < size) {
                                    Object obj3 = arrayList2.get(i);
                                    i++;
                                    spannableStringBuilder.append((CharSequence) "x");
                                    spannableStringBuilder.setSpan(new nn(((lsc) obj3).document, mnVar.getPaint().getFontMetricsInt()), spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 33);
                                    spannableStringBuilder.append((CharSequence) " ");
                                }
                                if (spannableStringBuilder.length() > 0) {
                                    spannableStringBuilder.append((CharSequence) " ");
                                }
                                spannableStringBuilder.append((CharSequence) nm.J2(fj6.M0(2131749617, null), false, nm.M(1.0f), nm.M(1.0f)));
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
                    spannableStringBuilder.append((CharSequence) nm.J2(fj6.M0(2131749617, null), false, nm.M(1.0f), nm.M(1.0f)));
                    mnVar.setText(spannableStringBuilder);
                }
                break;
        }
    }
}
