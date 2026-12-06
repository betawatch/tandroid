// default package

import android.app.Activity;
import android.text.SpannableStringBuilder;
import java.util.ArrayList;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class mo1 implements mkc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ long b;
    public final /* synthetic */ long c;
    public final /* synthetic */ Object d;

    public /* synthetic */ mo1(Object obj, long j, long j2, byte b) {
        this.a = b;
        this.d = obj;
        this.b = j;
        this.c = j2;
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0086 A[LOOP:1: B:19:0x0082->B:21:0x0086, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:25:0x00ba  */
    @Override // mkc
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(Object obj) {
        nvb nvbVar;
        SpannableStringBuilder spannableStringBuilder;
        int size;
        int i;
        byte b = this.a;
        Object obj2 = this.d;
        switch (b) {
            case 0:
                ((gw1) obj2).T9(this.b, this.c, (Long) obj);
                break;
            case 1:
                vr1 vr1Var = (vr1) obj2;
                Long l = (Long) obj;
                gw1 gw1Var = vr1Var.b;
                if (gw1Var.getParentActivity() != null) {
                    Activity parentActivity = gw1Var.getParentActivity();
                    String M0 = fg6.M0(2131745966, null);
                    int i2 = se2.p0(gw1Var.e) ? 2131745970 : 2131745971;
                    long j = this.b;
                    SpannableStringBuilder U2 = ul.U2(fg6.a0(null, null, i2, ai3.s(j)));
                    String H = l.longValue() > 0 ? fg6.H(',', "RemoveMessageFeeRefund", (int) l.longValue()) : null;
                    String M02 = fg6.M0(2131751775, null);
                    ep1 ep1Var = new ep1(vr1Var, j, this.c, l, (byte) 1);
                    nvbVar = ((e) gw1Var).resourceProvider;
                    xj.f0(parentActivity, M0, U2, H, M02, ep1Var, nvbVar, true);
                    break;
                }
                break;
            default:
                l1b l1bVar = (l1b) obj2;
                ArrayList arrayList = (ArrayList) obj;
                tm tmVar = l1bVar.F;
                if (this.b == this.c) {
                    l1bVar.e0 = arrayList;
                    tmVar.animate().alpha(l1bVar.s ? 0.0f : l1bVar.e0 != null ? 1.0f : 0.25f).setInterpolator(n63.h).setDuration(420L).start();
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
                                    spannableStringBuilder.setSpan(new um(((TL_stars.starGiftAttributeModel) obj3).document, tmVar.getPaint().getFontMetricsInt()), spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 33);
                                    spannableStringBuilder.append((CharSequence) " ");
                                }
                                if (spannableStringBuilder.length() > 0) {
                                    spannableStringBuilder.append((CharSequence) " ");
                                }
                                spannableStringBuilder.append((CharSequence) ul.G2(fg6.M0(2131749693, null), false, ul.M(1.0f), ul.M(1.0f)));
                                tmVar.setText(spannableStringBuilder);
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
                    spannableStringBuilder.append((CharSequence) ul.G2(fg6.M0(2131749693, null), false, ul.M(1.0f), ul.M(1.0f)));
                    tmVar.setText(spannableStringBuilder);
                }
                break;
        }
    }
}
