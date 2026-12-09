// default package

import android.app.Activity;
import android.text.SpannableStringBuilder;
import java.util.ArrayList;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ro1 implements glc {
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
    @Override // glc
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(Object obj) {
        iwb iwbVar;
        SpannableStringBuilder spannableStringBuilder;
        int size;
        int i;
        byte b = this.a;
        Object obj2 = this.d;
        switch (b) {
            case 0:
                ((kw1) obj2).T9(this.b, this.c, (Long) obj);
                break;
            case 1:
                as1 as1Var = (as1) obj2;
                Long l = (Long) obj;
                kw1 kw1Var = as1Var.b;
                if (kw1Var.getParentActivity() != null) {
                    Activity parentActivity = kw1Var.getParentActivity();
                    String M0 = kh6.M0(2131745957, null);
                    int i2 = we2.p0(kw1Var.e) ? 2131745961 : 2131745962;
                    long j = this.b;
                    SpannableStringBuilder V2 = bm.V2(kh6.a0(null, null, i2, gi3.s(j)));
                    String H = l.longValue() > 0 ? kh6.H(',', "RemoveMessageFeeRefund", (int) l.longValue()) : null;
                    String M02 = kh6.M0(2131751775, null);
                    jp1 jp1Var = new jp1(as1Var, j, this.c, l, (byte) 1);
                    iwbVar = ((e) kw1Var).resourceProvider;
                    dk.f0(parentActivity, M0, V2, H, M02, jp1Var, iwbVar, true);
                    break;
                }
                break;
            default:
                g2b g2bVar = (g2b) obj2;
                ArrayList arrayList = (ArrayList) obj;
                an anVar = g2bVar.F;
                if (this.b == this.c) {
                    g2bVar.e0 = arrayList;
                    anVar.animate().alpha(g2bVar.s ? 0.0f : g2bVar.e0 != null ? 1.0f : 0.25f).setInterpolator(t63.h).setDuration(420L).start();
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
                                spannableStringBuilder.append((CharSequence) bm.H2(kh6.M0(2131749694, null), false, bm.M(1.0f), bm.M(1.0f)));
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
                    spannableStringBuilder.append((CharSequence) bm.H2(kh6.M0(2131749694, null), false, bm.M(1.0f), bm.M(1.0f)));
                    anVar.setText(spannableStringBuilder);
                }
                break;
        }
    }
}
