// default package

import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.tgnet.tl.TL_stars;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class v1b implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ g2b b;

    public /* synthetic */ v1b(g2b g2bVar, byte b) {
        this.a = b;
        this.b = g2bVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        e2b e2bVar;
        byte b = this.a;
        boolean z = true;
        g2b g2bVar = this.b;
        switch (b) {
            case 0:
                if (g2bVar.Q.getAlpha() >= 1.0f) {
                    g2bVar.h0.run();
                    break;
                }
                break;
            case 1:
                if (g2bVar.Q.getAlpha() >= 1.0f) {
                    g2bVar.h0.run();
                    break;
                }
                break;
            case 2:
                g2bVar.b((w1b) view);
                break;
            case 3:
                g2bVar.b((w1b) view);
                break;
            case 4:
                g2b g2bVar2 = this.b;
                LinearLayout linearLayout = g2bVar2.H;
                e2b[] e2bVarArr = g2bVar2.n;
                if (g2bVar2.getAlpha() >= 1.0f && !g2bVar2.i0) {
                    if (g2bVar2.k0) {
                        g2bVar2.a(g2bVar2.a0, g2bVar2.b0, g2bVar2.c0, g2bVar2.d0);
                        break;
                    } else {
                        ArrayList arrayList = new ArrayList();
                        for (e2b e2bVar2 : e2bVarArr) {
                            if (e2bVar2 != null) {
                                TL_stars.StarGift starGift = e2bVar2.h;
                                if ((starGift != null ? starGift : null) != null) {
                                    if (starGift == null) {
                                        starGift = null;
                                    }
                                    arrayList.add(starGift);
                                }
                            }
                        }
                        if (!arrayList.isEmpty() && g2bVar2.f0 != null) {
                            TextView textView = g2bVar2.L;
                            g2bVar2.i0 = true;
                            g2bVar2.k0 = false;
                            yl5 yl5Var = g2bVar2.U;
                            if (yl5Var != null) {
                                yl5Var.f(true);
                                g2bVar2.U = null;
                            }
                            textView.setText("");
                            g2bVar2.M.setText(kh6.a0(null, null, 2131749716, fc.J0(g2bVar2.getGiftsSuccessChance())));
                            for (int i = 0; i < e2bVarArr.length; i++) {
                                e2b e2bVar3 = e2bVarArr[i];
                                if (e2bVar3 != null) {
                                    e2bVar3.setClickable(false);
                                    e2b e2bVar4 = e2bVarArr[i];
                                    TL_stars.StarGift starGift2 = e2bVar4.h;
                                    if (starGift2 == null) {
                                        starGift2 = null;
                                    }
                                    if (starGift2 == null) {
                                        e2bVar4.animate().alpha(0.0f).start();
                                    }
                                }
                            }
                            int i2 = 0;
                            while (true) {
                                if (i2 < e2bVarArr.length) {
                                    e2b e2bVar5 = e2bVarArr[i2];
                                    if (e2bVar5 != null) {
                                        TL_stars.StarGift starGift3 = e2bVar5.h;
                                        if ((starGift3 != null ? starGift3 : null) != null) {
                                            if (starGift3 == null) {
                                                starGift3 = null;
                                            }
                                            textView.setText(starGift3.title + " #" + kh6.E(starGift3.num, ','));
                                        }
                                    }
                                    i2++;
                                }
                            }
                            g2bVar2.R.animate().alpha(0.0f).start();
                            linearLayout.animate().alpha(0.0f).start();
                            g2bVar2.S.animate().alpha(1.0f).start();
                            g2bVar2.Q.animate().alpha(0.25f).start();
                            g2bVar2.K.d();
                            ArrayList arrayList2 = new ArrayList();
                            for (e2b e2bVar6 : e2bVarArr) {
                                TL_stars.StarGift starGift4 = e2bVar6.h;
                                if ((starGift4 != null ? starGift4 : null) != null) {
                                    if (starGift4 == null) {
                                        starGift4 = null;
                                    }
                                    arrayList2.add(starGift4);
                                }
                            }
                            g2bVar2.f0.a(arrayList2, new lg7(g2bVar2, arrayList2, (byte) 12), new jea(g2bVar2, (byte) 20));
                            break;
                        } else {
                            bm.E3(linearLayout);
                            break;
                        }
                    }
                }
                break;
            default:
                e2b e2bVar7 = (e2b) view;
                TL_stars.StarGift starGift5 = e2bVar7.h;
                if (starGift5 == null) {
                    starGift5 = null;
                }
                if (starGift5 != null && !e2bVar7.n) {
                    e2bVar7.a(null, true);
                    g2bVar.d(true);
                    break;
                } else {
                    int i3 = 0;
                    while (true) {
                        e2b[] e2bVarArr2 = g2bVar.n;
                        if (i3 < e2bVarArr2.length && (e2bVar = e2bVarArr2[i3]) != view) {
                            if (e2bVar != null) {
                                TL_stars.StarGift starGift6 = e2bVar.h;
                                if (starGift6 == null) {
                                    starGift6 = null;
                                }
                                if (starGift6 != null) {
                                    z = false;
                                }
                            }
                            i3++;
                        }
                    }
                    g2bVar.g0.a(new jp9(g2bVar, e2bVar7, (byte) 12), Boolean.valueOf(z));
                    break;
                }
                break;
        }
    }
}
