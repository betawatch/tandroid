// default package

import android.app.Activity;
import android.text.SpannableStringBuilder;
import java.util.ArrayList;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes2.dex */
public final /* synthetic */ class gn1 implements vhc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ long b;
    public final /* synthetic */ long c;
    public final /* synthetic */ Object d;

    public /* synthetic */ gn1(Object obj, long j, long j2, byte b) {
        this.a = b;
        this.d = obj;
        this.b = j;
        this.c = j2;
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0086 A[LOOP:1: B:19:0x0082->B:21:0x0086, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:25:0x00ba  */
    @Override // vhc
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(Object obj) {
        atb atbVar;
        SpannableStringBuilder spannableStringBuilder;
        int size;
        int i;
        byte b = this.a;
        Object obj2 = this.d;
        switch (b) {
            case 0:
                ((ov1) obj2).T9(this.b, this.c, (Long) obj);
                break;
            case 1:
                cr1 cr1Var = (cr1) obj2;
                Long l = (Long) obj;
                ov1 ov1Var = cr1Var.b;
                if (ov1Var.getParentActivity() != null) {
                    Activity parentActivity = ov1Var.getParentActivity();
                    String M0 = ue6.M0(2131746005, null);
                    int i2 = ae2.p0(ov1Var.e) ? 2131746009 : 2131746010;
                    long j = this.b;
                    SpannableStringBuilder T2 = gl.T2(ue6.a0(null, null, i2, bh3.s(j)));
                    String H = l.longValue() > 0 ? ue6.H(',', "RemoveMessageFeeRefund", (int) l.longValue()) : null;
                    String M02 = ue6.M0(2131751774, null);
                    tn1 tn1Var = new tn1(cr1Var, j, this.c, l, (byte) 1);
                    atbVar = ((e) ov1Var).resourceProvider;
                    ij.f0(parentActivity, M0, T2, H, M02, tn1Var, atbVar, true);
                    break;
                }
                break;
            default:
                wya wyaVar = (wya) obj2;
                ArrayList arrayList = (ArrayList) obj;
                fm fmVar = wyaVar.F;
                if (this.b == this.c) {
                    wyaVar.e0 = arrayList;
                    fmVar.animate().alpha(wyaVar.s ? 0.0f : wyaVar.e0 != null ? 1.0f : 0.25f).setInterpolator(q53.h).setDuration(420L).start();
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
                                    spannableStringBuilder.setSpan(new gm(((TL_stars.starGiftAttributeModel) obj3).document, fmVar.getPaint().getFontMetricsInt()), spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 33);
                                    spannableStringBuilder.append((CharSequence) " ");
                                }
                                if (spannableStringBuilder.length() > 0) {
                                    spannableStringBuilder.append((CharSequence) " ");
                                }
                                spannableStringBuilder.append((CharSequence) gl.F2(ue6.M0(2131749692, null), false, gl.M(1.0f), gl.M(1.0f)));
                                fmVar.setText(spannableStringBuilder);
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
                    spannableStringBuilder.append((CharSequence) gl.F2(ue6.M0(2131749692, null), false, gl.M(1.0f), gl.M(1.0f)));
                    fmVar.setText(spannableStringBuilder);
                }
                break;
        }
    }
}
