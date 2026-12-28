// default package

import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.util.LongSparseArray;
import android.view.View;
import android.widget.TableRow;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.g0;
import org.telegram.ui.Components.i0;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.SessionsActivity;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class dja implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ dja(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        e R;
        byte b = this.a;
        byte b2 = 0;
        Object obj = this.b;
        switch (b) {
            case 0:
                SessionsActivity sessionsActivity = ((eja) obj).f;
                if (sessionsActivity.getParentActivity() != null) {
                    if (sessionsActivity.getParentActivity().checkSelfPermission("android.permission.CAMERA") != 0) {
                        sessionsActivity.getParentActivity().requestPermissions(new String[]{"android.permission.CAMERA"}, 34);
                        break;
                    } else {
                        bc1.r0(sessionsActivity.getParentActivity(), 2, new cja(sessionsActivity));
                        break;
                    }
                }
                break;
            case 1:
                ana anaVar = (ana) ((wz3) obj).w;
                ArrayList arrayList = anaVar.s;
                if (!arrayList.isEmpty()) {
                    anaVar.r = TextUtils.join(" ", arrayList).toString();
                    anaVar.n = false;
                    anaVar.d();
                    anaVar.x = null;
                    if (anaVar.b != 0) {
                        anaVar.b = (byte) 0;
                        zma zmaVar = anaVar.L;
                        if (zmaVar != null) {
                            ((hk3) zmaVar).g(0);
                            break;
                        }
                    }
                }
                break;
            case 2:
                e eVar = ((ipa) obj).f.k1;
                if (eVar != null && eVar.getParentLayout() != null) {
                    ((ActionBarLayout) eVar.getParentLayout()).p();
                    break;
                }
                break;
            case 3:
                ((i7a) obj).run();
                break;
            case 4:
                yqa yqaVar = (yqa) obj;
                if (yqaVar.d != null) {
                    int intValue = ((Integer) view.getTag()).intValue();
                    wqa wqaVar = yqaVar.d;
                    int i = yqaVar.c[intValue];
                    xa7 xa7Var = yqaVar.b[intValue];
                    ul4 ul4Var = ((sl4) ((mk4) wqaVar).a).d;
                    SpannableStringBuilder[] spannableStringBuilderArr = ul4.w0;
                    ul4Var.e(i, yqaVar, xa7Var, intValue);
                    break;
                }
                break;
            case 5:
                ((ysa) obj).i0();
                break;
            case 6:
                pta ptaVar = (pta) obj;
                if (!ptaVar.y.f && ptaVar.H.f) {
                    if (ptaVar.x.f) {
                        mta mtaVar = ptaVar.a;
                        int i2 = ptaVar.b;
                        c6 c6Var = mtaVar.n0;
                        if (c6Var != null) {
                            c6Var.b(i2);
                            break;
                        }
                    } else if (ptaVar.c == ota.b) {
                        nm.F3(4.0f, ptaVar, null);
                        break;
                    }
                }
                break;
            case 7:
                ((gza) obj).dismiss();
                break;
            case 8:
                ((TableRow) obj).performClick();
                break;
            case 9:
                ((p0b) obj).run();
                break;
            case 10:
                ((p0b) obj).run();
                break;
            case 11:
                h2b h2bVar = (h2b) obj;
                new i7b(h2bVar.b, h2bVar.g).show();
                break;
            case 12:
                ((a3b) obj).dismiss();
                break;
            case 13:
                ((v5b) obj).run();
                break;
            case 14:
                if (((g7b) ((ys0) obj).d).e > 0 && (R = LaunchActivity.R()) != null) {
                    ai0 ai0Var = new ai0();
                    ai0Var.a = true;
                    R.showAsSheet(new s7b(), ai0Var);
                    break;
                }
                break;
            case 15:
                ((gab) obj).dismiss();
                e R2 = LaunchActivity.R();
                if (R2 != null) {
                    R2.showDialog(new lt8(R2, 14, false));
                    break;
                }
                break;
            case 16:
                ((zab) obj).b.getImageReceiver().u0(false);
                break;
            case 17:
                nm.i3((i7a) obj, 100L);
                break;
            case 18:
                rbb rbbVar = (rbb) obj;
                TextView textView = rbbVar.I;
                TextView textView2 = rbbVar.H;
                ct8 ct8Var = rbbVar.J;
                if (ct8Var.getVisibility() != 0 || !ct8Var.y.isEnabled()) {
                    if (textView2.getVisibility() == 0 && textView2.isEnabled()) {
                        textView2.performClick();
                        break;
                    } else if (textView.getVisibility() == 0 && textView.isEnabled()) {
                        textView.performClick();
                        break;
                    }
                } else {
                    ct8Var.performClick();
                    break;
                }
                break;
            case 19:
                zcb zcbVar = (zcb) obj;
                LongSparseArray longSparseArray = zcbVar.n;
                xc4 xc4Var = (xc4) view.getParent();
                rrc stickerSet = xc4Var.getStickerSet();
                if (stickerSet != null && zcbVar.h.indexOfKey(stickerSet.set.id) < 0 && longSparseArray.indexOfKey(stickerSet.set.id) < 0) {
                    if (xc4Var.r) {
                        longSparseArray.put(stickerSet.set.id, stickerSet);
                        ((d1f) zcbVar.e.b).h(xc4Var.getStickerSet());
                        break;
                    } else {
                        zcbVar.F(stickerSet, xc4Var);
                        break;
                    }
                }
                break;
            case 20:
                ((tgb) obj).onBackPressed();
                break;
            case 21:
                chb chbVar = (chb) obj;
                chbVar.onClick(chbVar.b);
                break;
            case 22:
                ohb ohbVar = (ohb) ((v78) obj).h;
                if (ohbVar != null) {
                    ohbVar.run();
                    break;
                }
                break;
            case 23:
                zjb zjbVar = (zjb) obj;
                zjbVar.b.x1.animate().alpha(0.0f).setDuration(150L).setListener(new jkb(zjbVar, b2)).start();
                break;
            case 24:
                ((zce) obj).dismiss();
                break;
            case 25:
                g0 g0Var = ((i0) obj).b;
                g0Var.setText("");
                nm.J3(g0Var);
                break;
            case 26:
                ((ooe) obj).b(true);
                break;
            case 27:
                ((ooe) ((ap0) obj).c).b(true);
                break;
            case 28:
                dse dseVar = (dse) obj;
                ArrayList arrayList2 = dseVar.f;
                HashSet hashSet = dseVar.x;
                if (!hashSet.isEmpty()) {
                    qzc b22 = dseVar.getMessagesController().b2(Long.valueOf(dseVar.getUserConfig().e()));
                    ArrayList arrayList3 = new ArrayList();
                    for (int i3 = 0; i3 < arrayList2.size(); i3++) {
                        if (hashSet.contains(Long.valueOf(((tub) arrayList2.get(i3)).id))) {
                            arrayList3.add((tub) arrayList2.get(i3));
                        }
                    }
                    for (int i4 = 0; i4 < arrayList3.size(); i4++) {
                        tub tubVar = (tub) arrayList3.get(i4);
                        dseVar.getMessagesController().h4(tubVar, false);
                        dseVar.getMessagesController().e0(tubVar.id, b22);
                    }
                    dseVar.finishFragment();
                    break;
                }
                break;
            default:
                ((sse) obj).b.getImageReceiver().u0(false);
                break;
        }
    }
}
