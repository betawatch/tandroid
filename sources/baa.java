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

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class baa implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ baa(Object obj, byte b) {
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
                SessionsActivity sessionsActivity = ((caa) obj).f;
                if (sessionsActivity.getParentActivity() != null) {
                    if (sessionsActivity.getParentActivity().checkSelfPermission("android.permission.CAMERA") != 0) {
                        sessionsActivity.getParentActivity().requestPermissions(new String[]{"android.permission.CAMERA"}, 34);
                        break;
                    } else {
                        hb1.r0(sessionsActivity.getParentActivity(), 2, new lu6(sessionsActivity));
                        break;
                    }
                }
                break;
            case 1:
                tda tdaVar = (tda) ((tw3) obj).w;
                ArrayList arrayList = tdaVar.s;
                if (!arrayList.isEmpty()) {
                    tdaVar.r = TextUtils.join(" ", arrayList).toString();
                    tdaVar.n = false;
                    tdaVar.d();
                    tdaVar.x = null;
                    if (tdaVar.b != 0) {
                        tdaVar.b = (byte) 0;
                        sda sdaVar = tdaVar.L;
                        if (sdaVar != null) {
                            ((oh3) sdaVar).e(0);
                            break;
                        }
                    }
                }
                break;
            case 2:
                e eVar = ((yga) ((ci1) obj).h).k1;
                if (eVar != null && eVar.getParentLayout() != null) {
                    ((ActionBarLayout) eVar.getParentLayout()).p();
                    break;
                }
                break;
            case 3:
                ((j1a) obj).run();
                break;
            case 4:
                cha chaVar = (cha) obj;
                if (chaVar.d != null) {
                    int intValue = ((Integer) view.getTag()).intValue();
                    aha ahaVar = chaVar.d;
                    int i = chaVar.c[intValue];
                    n57 n57Var = chaVar.b[intValue];
                    oh4 oh4Var = (oh4) ((st) ((kg4) ahaVar).a).e;
                    SpannableStringBuilder[] spannableStringBuilderArr = oh4.w0;
                    oh4Var.e(i, chaVar, n57Var, intValue);
                    break;
                }
                break;
            case 5:
                ((eja) obj).g0();
                break;
            case 6:
                vja vjaVar = (vja) obj;
                if (!vjaVar.y.f && vjaVar.H.f) {
                    if (vjaVar.x.f) {
                        sja sjaVar = vjaVar.a;
                        int i2 = vjaVar.b;
                        e6 e6Var = sjaVar.n0;
                        if (e6Var != null) {
                            e6Var.b(i2);
                            break;
                        }
                    } else if (vjaVar.c == uja.b) {
                        pm.F3(4.0f, vjaVar, null);
                        break;
                    }
                }
                break;
            case 7:
                ((mpa) obj).dismiss();
                break;
            case 8:
                ((TableRow) obj).performClick();
                break;
            case 9:
                ((xqa) obj).run();
                break;
            case 10:
                ((xqa) obj).run();
                break;
            case 11:
                hsa hsaVar = (hsa) obj;
                new exa(hsaVar.b, hsaVar.g).show();
                break;
            case 12:
                ((zsa) obj).dismiss();
                break;
            case 13:
                ((uva) obj).run();
                break;
            case 14:
                if (((cxa) ((ls0) obj).d).e > 0 && (R = LaunchActivity.R()) != null) {
                    th0 th0Var = new th0();
                    th0Var.a = true;
                    R.showAsSheet(new oxa(), th0Var);
                    break;
                }
                break;
            case 15:
                ((zza) obj).dismiss();
                e R2 = LaunchActivity.R();
                if (R2 != null) {
                    R2.showDialog(new gn8(R2, 14, false));
                    break;
                }
                break;
            case 16:
                ((r0b) obj).b.getImageReceiver().u0(false);
                break;
            case 17:
                pm.i3((j1a) obj, 100L);
                break;
            case 18:
                j1b j1bVar = (j1b) obj;
                TextView textView = j1bVar.I;
                TextView textView2 = j1bVar.H;
                xm8 xm8Var = j1bVar.J;
                if (xm8Var.getVisibility() != 0 || !xm8Var.y.isEnabled()) {
                    if (textView2.getVisibility() == 0 && textView2.isEnabled()) {
                        textView2.performClick();
                        break;
                    } else if (textView.getVisibility() == 0 && textView.isEnabled()) {
                        textView.performClick();
                        break;
                    }
                } else {
                    xm8Var.performClick();
                    break;
                }
                break;
            case 19:
                k2b k2bVar = (k2b) obj;
                LongSparseArray longSparseArray = k2bVar.n;
                f94 f94Var = (f94) view.getParent();
                vzc stickerSet = f94Var.getStickerSet();
                if (stickerSet != null && k2bVar.h.indexOfKey(stickerSet.set.id) < 0 && longSparseArray.indexOfKey(stickerSet.set.id) < 0) {
                    if (f94Var.r) {
                        longSparseArray.put(stickerSet.set.id, stickerSet);
                        ((i13) k2bVar.e.b).k(f94Var.getStickerSet());
                        break;
                    } else {
                        k2bVar.F(stickerSet, f94Var);
                        break;
                    }
                }
                break;
            case 20:
                ((b6b) obj).onBackPressed();
                break;
            case 21:
                k6b k6bVar = (k6b) obj;
                k6bVar.onClick(k6bVar.b);
                break;
            case 22:
                v6b v6bVar = (v6b) ((l28) obj).h;
                if (v6bVar != null) {
                    v6bVar.run();
                    break;
                }
                break;
            case 23:
                g9b g9bVar = (g9b) obj;
                g9bVar.b.x1.animate().alpha(0.0f).setDuration(150L).setListener(new o9b(g9bVar, b2)).start();
                break;
            case 24:
                ((dpe) obj).dismiss();
                break;
            case 25:
                gcf gcfVar = (gcf) obj;
                if (!gcfVar.b0) {
                    gcfVar.f0.run();
                }
                gcfVar.e();
                break;
            case 26:
                g0 g0Var = ((i0) obj).b;
                g0Var.setText("");
                pm.J3(g0Var);
                break;
            case 27:
                ((p0f) obj).b(true);
                break;
            case 28:
                ((p0f) ((qo0) obj).c).b(true);
                break;
            default:
                e4f e4fVar = (e4f) obj;
                ArrayList arrayList2 = e4fVar.f;
                HashSet hashSet = e4fVar.x;
                if (!hashSet.isEmpty()) {
                    w8d b22 = e4fVar.getMessagesController().b2(Long.valueOf(e4fVar.getUserConfig().e()));
                    ArrayList arrayList3 = new ArrayList();
                    for (int i3 = 0; i3 < arrayList2.size(); i3++) {
                        if (hashSet.contains(Long.valueOf(((jlb) arrayList2.get(i3)).id))) {
                            arrayList3.add((jlb) arrayList2.get(i3));
                        }
                    }
                    for (int i4 = 0; i4 < arrayList3.size(); i4++) {
                        jlb jlbVar = (jlb) arrayList3.get(i4);
                        e4fVar.getMessagesController().f4(false, jlbVar);
                        e4fVar.getMessagesController().e0(jlbVar.id, b22);
                    }
                    e4fVar.finishFragment();
                    break;
                }
                break;
        }
    }
}
