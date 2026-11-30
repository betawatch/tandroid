// default package

import android.app.Activity;
import android.text.SpannableStringBuilder;
import java.util.ArrayList;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class um1 implements ngc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ long b;
    public final /* synthetic */ long c;
    public final /* synthetic */ Object d;

    public /* synthetic */ um1(Object obj, long j, long j2, byte b) {
        this.a = b;
        this.d = obj;
        this.b = j;
        this.c = j2;
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0086 A[LOOP:1: B:19:0x0082->B:21:0x0086, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:25:0x00ba  */
    @Override // ngc
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(Object obj) {
        trb trbVar;
        SpannableStringBuilder spannableStringBuilder;
        int size;
        int i;
        byte b = this.a;
        Object obj2 = this.d;
        switch (b) {
            case 0:
                ((cv1) obj2).S9(this.b, this.c, (Long) obj);
                break;
            case 1:
                qq1 qq1Var = (qq1) obj2;
                Long l = (Long) obj;
                cv1 cv1Var = qq1Var.b;
                if (cv1Var.getParentActivity() != null) {
                    Activity parentActivity = cv1Var.getParentActivity();
                    String M0 = xd6.M0(2131746010, null);
                    int i2 = gd2.p0(cv1Var.e) ? 2131746014 : 2131746015;
                    long j = this.b;
                    SpannableStringBuilder T2 = hl.T2(xd6.a0(null, null, i2, ig3.s(j)));
                    String H = l.longValue() > 0 ? xd6.H(',', "RemoveMessageFeeRefund", (int) l.longValue()) : null;
                    String M02 = xd6.M0(2131751774, null);
                    hn1 hn1Var = new hn1(qq1Var, j, this.c, l, (byte) 1);
                    trbVar = ((e) cv1Var).resourceProvider;
                    jj.f0(parentActivity, M0, T2, H, M02, hn1Var, trbVar, true);
                    break;
                }
                break;
            default:
                rxa rxaVar = (rxa) obj2;
                ArrayList arrayList = (ArrayList) obj;
                gm gmVar = rxaVar.F;
                if (this.b == this.c) {
                    rxaVar.e0 = arrayList;
                    gmVar.animate().alpha(rxaVar.s ? 0.0f : rxaVar.e0 != null ? 1.0f : 0.25f).setInterpolator(v43.h).setDuration(420L).start();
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
                                    spannableStringBuilder.setSpan(new hm(((TL_stars.starGiftAttributeModel) obj3).document, gmVar.getPaint().getFontMetricsInt()), spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 33);
                                    spannableStringBuilder.append((CharSequence) " ");
                                }
                                if (spannableStringBuilder.length() > 0) {
                                    spannableStringBuilder.append((CharSequence) " ");
                                }
                                spannableStringBuilder.append((CharSequence) hl.F2(xd6.M0(2131749692, null), false, hl.M(1.0f), hl.M(1.0f)));
                                gmVar.setText(spannableStringBuilder);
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
                    spannableStringBuilder.append((CharSequence) hl.F2(xd6.M0(2131749692, null), false, hl.M(1.0f), hl.M(1.0f)));
                    gmVar.setText(spannableStringBuilder);
                }
                break;
        }
    }
}
