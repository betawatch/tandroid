// default package

import android.app.Activity;
import android.text.SpannableStringBuilder;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class rn1 implements xjf {
    public final /* synthetic */ byte a;
    public final /* synthetic */ long b;
    public final /* synthetic */ long c;
    public final /* synthetic */ Object d;

    public /* synthetic */ rn1(Object obj, long j, long j2, byte b) {
        this.a = b;
        this.d = obj;
        this.b = j;
        this.c = j2;
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0086 A[LOOP:1: B:19:0x0082->B:21:0x0086, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:25:0x00ba  */
    @Override // xjf
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(Object obj) {
        ave aveVar;
        SpannableStringBuilder spannableStringBuilder;
        int size;
        int i;
        byte b = this.a;
        Object obj2 = this.d;
        switch (b) {
            case 0:
                ((ku1) obj2).ea(this.b, this.c, (Long) obj);
                break;
            case 1:
                wq1 wq1Var = (wq1) obj2;
                Long l = (Long) obj;
                ku1 ku1Var = (ku1) wq1Var.c;
                if (ku1Var.getParentActivity() != null) {
                    Activity parentActivity = ku1Var.getParentActivity();
                    String M0 = md6.M0(2131745822, null);
                    int i2 = lc2.p0(ku1Var.e) ? 2131745826 : 2131745827;
                    long j = this.b;
                    SpannableStringBuilder X2 = pm.X2(md6.a0(null, null, i2, pth.s(j)));
                    String H = l.longValue() > 0 ? md6.H(',', "RemoveMessageFeeRefund", (int) l.longValue()) : null;
                    String M02 = md6.M0(2131751740, null);
                    go1 go1Var = new go1(wq1Var, j, this.c, l, (byte) 1);
                    aveVar = ((e) ku1Var).resourceProvider;
                    sk.f0(parentActivity, M0, X2, H, M02, go1Var, aveVar, true);
                    break;
                }
                break;
            default:
                dsa dsaVar = (dsa) obj2;
                ArrayList arrayList = (ArrayList) obj;
                on onVar = dsaVar.I;
                if (this.b == this.c) {
                    dsaVar.h0 = arrayList;
                    onVar.animate().alpha(dsaVar.s ? 0.0f : dsaVar.h0 != null ? 1.0f : 0.25f).setInterpolator(q33.h).setDuration(420L).start();
                    ArrayList arrayList2 = new ArrayList();
                    for (int i3 = 0; i3 < arrayList.size(); i3++) {
                        if ((arrayList.get(i3) instanceof swc) && !(((ewc) arrayList.get(i3)).rarity instanceof lwc)) {
                            arrayList2.add((swc) arrayList.get(i3));
                            if (arrayList2.size() >= 3) {
                                spannableStringBuilder = new SpannableStringBuilder();
                                size = arrayList2.size();
                                i = 0;
                                while (i < size) {
                                    Object obj3 = arrayList2.get(i);
                                    i++;
                                    spannableStringBuilder.append((CharSequence) "x");
                                    spannableStringBuilder.setSpan(new pn(((swc) obj3).document, onVar.getPaint().getFontMetricsInt()), spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 33);
                                    spannableStringBuilder.append((CharSequence) " ");
                                }
                                if (spannableStringBuilder.length() > 0) {
                                    spannableStringBuilder.append((CharSequence) " ");
                                }
                                spannableStringBuilder.append((CharSequence) pm.J2(md6.M0(2131749617, null), false, pm.M(1.0f), pm.M(1.0f)));
                                onVar.setText(spannableStringBuilder);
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
                    spannableStringBuilder.append((CharSequence) pm.J2(md6.M0(2131749617, null), false, pm.M(1.0f), pm.M(1.0f)));
                    onVar.setText(spannableStringBuilder);
                }
                break;
        }
    }
}
