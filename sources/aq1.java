// default package

import android.app.Activity;
import android.text.SpannableStringBuilder;
import java.util.ArrayList;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final /* synthetic */ class aq1 implements qhe {
    public final /* synthetic */ byte a;
    public final /* synthetic */ long b;
    public final /* synthetic */ long c;
    public final /* synthetic */ Object d;

    public /* synthetic */ aq1(Object obj, long j, long j2, byte b) {
        this.a = b;
        this.d = obj;
        this.b = j;
        this.c = j2;
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0086 A[LOOP:1: B:19:0x0082->B:21:0x0086, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:25:0x00ba  */
    @Override // qhe
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(Object obj) {
        krd krdVar;
        SpannableStringBuilder spannableStringBuilder;
        int size;
        int i;
        byte b = this.a;
        Object obj2 = this.d;
        switch (b) {
            case 0:
                ((rx1) obj2).ea(this.b, this.c, (Long) obj);
                break;
            case 1:
                it1 it1Var = (it1) obj2;
                Long l = (Long) obj;
                rx1 rx1Var = it1Var.b;
                if (rx1Var.getParentActivity() != null) {
                    Activity parentActivity = rx1Var.getParentActivity();
                    String M0 = qo6.M0(2131745855, null);
                    int i2 = yg2.p0(rx1Var.e) ? 2131745859 : 2131745860;
                    long j = this.b;
                    SpannableStringBuilder X2 = an.X2(qo6.a0(null, null, i2, dm3.s(j)));
                    String H = l.longValue() > 0 ? qo6.H(',', "RemoveMessageFeeRefund", (int) l.longValue()) : null;
                    String M02 = qo6.M0(2131751740, null);
                    oq1 oq1Var = new oq1(it1Var, j, this.c, l, (byte) 1);
                    krdVar = ((e) rx1Var).resourceProvider;
                    dl.f0(parentActivity, M0, X2, H, M02, oq1Var, krdVar, true);
                    break;
                }
                break;
            default:
                fdb fdbVar = (fdb) obj2;
                ArrayList arrayList = (ArrayList) obj;
                zn znVar = fdbVar.I;
                if (this.b == this.c) {
                    fdbVar.h0 = arrayList;
                    znVar.animate().alpha(fdbVar.s ? 0.0f : fdbVar.h0 != null ? 1.0f : 0.25f).setInterpolator(d93.h).setDuration(420L).start();
                    ArrayList arrayList2 = new ArrayList();
                    for (int i3 = 0; i3 < arrayList.size(); i3++) {
                        if ((arrayList.get(i3) instanceof TL_stars.starGiftAttributeModel) && !(((TL_stars.StarGiftAttribute) arrayList.get(i3)).rarity instanceof a9c)) {
                            arrayList2.add((TL_stars.starGiftAttributeModel) arrayList.get(i3));
                            if (arrayList2.size() >= 3) {
                                spannableStringBuilder = new SpannableStringBuilder();
                                size = arrayList2.size();
                                i = 0;
                                while (i < size) {
                                    Object obj3 = arrayList2.get(i);
                                    i++;
                                    spannableStringBuilder.append((CharSequence) "x");
                                    spannableStringBuilder.setSpan(new ao(((TL_stars.starGiftAttributeModel) obj3).document, znVar.getPaint().getFontMetricsInt()), spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 33);
                                    spannableStringBuilder.append((CharSequence) " ");
                                }
                                if (spannableStringBuilder.length() > 0) {
                                    spannableStringBuilder.append((CharSequence) " ");
                                }
                                spannableStringBuilder.append((CharSequence) an.J2(qo6.M0(2131749617, null), false, an.M(1.0f), an.M(1.0f)));
                                znVar.setText(spannableStringBuilder);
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
                    spannableStringBuilder.append((CharSequence) an.J2(qo6.M0(2131749617, null), false, an.M(1.0f), an.M(1.0f)));
                    znVar.setText(spannableStringBuilder);
                }
                break;
        }
    }
}
