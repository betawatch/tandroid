// default package

import android.app.Activity;
import android.text.SpannableStringBuilder;
import java.util.ArrayList;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final /* synthetic */ class jo1 implements cqc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ long b;
    public final /* synthetic */ long c;
    public final /* synthetic */ Object d;

    public /* synthetic */ jo1(Object obj, long j, long j2, byte b) {
        this.a = b;
        this.d = obj;
        this.b = j;
        this.c = j2;
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0086 A[LOOP:1: B:19:0x0082->B:21:0x0086, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:25:0x00ba  */
    @Override // cqc
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(Object obj) {
        k0c k0cVar;
        SpannableStringBuilder spannableStringBuilder;
        int size;
        int i;
        byte b = this.a;
        Object obj2 = this.d;
        switch (b) {
            case 0:
                ((zv1) obj2).S9(this.b, this.c, (Long) obj);
                break;
            case 1:
                qr1 qr1Var = (qr1) obj2;
                Long l = (Long) obj;
                zv1 zv1Var = qr1Var.b;
                if (zv1Var.getParentActivity() != null) {
                    Activity parentActivity = zv1Var.getParentActivity();
                    String M0 = wi6.M0(2131745883, null);
                    int i2 = bf2.p0(zv1Var.e) ? 2131745887 : 2131745888;
                    long j = this.b;
                    SpannableStringBuilder W2 = bm.W2(wi6.a0(null, null, i2, qi3.s(j)));
                    String H = l.longValue() > 0 ? wi6.H(',', "RemoveMessageFeeRefund", (int) l.longValue()) : null;
                    String M02 = wi6.M0(2131751773, null);
                    ap1 ap1Var = new ap1(qr1Var, j, this.c, l, (byte) 1);
                    k0cVar = ((e) zv1Var).resourceProvider;
                    dk.f0(parentActivity, M0, W2, H, M02, ap1Var, k0cVar, true);
                    break;
                }
                break;
            default:
                n5b n5bVar = (n5b) obj2;
                ArrayList arrayList = (ArrayList) obj;
                an anVar = n5bVar.F;
                if (this.b == this.c) {
                    n5bVar.e0 = arrayList;
                    anVar.animate().alpha(n5bVar.s ? 0.0f : n5bVar.e0 != null ? 1.0f : 0.25f).setInterpolator(a73.h).setDuration(420L).start();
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
                                spannableStringBuilder.append((CharSequence) bm.I2(wi6.M0(2131749651, null), false, bm.M(1.0f), bm.M(1.0f)));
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
                    spannableStringBuilder.append((CharSequence) bm.I2(wi6.M0(2131749651, null), false, bm.M(1.0f), bm.M(1.0f)));
                    anVar.setText(spannableStringBuilder);
                }
                break;
        }
    }
}
