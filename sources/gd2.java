// default package

import android.content.Context;
import android.graphics.Point;
import android.text.SpannableStringBuilder;
import android.text.TextPaint;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Locale;
import org.telegram.messenger.beta.R;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.RadioButton;
import org.telegram.ui.Dictation.DictationAsr;
import org.telegram.ui.LanguageSelectActivity;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class gd2 extends z79 {
    public final /* synthetic */ byte c;
    public final Context d;
    public boolean e;
    public final /* synthetic */ Object f;

    public gd2(hd2 hd2Var, Context context) {
        this.c = (byte) 0;
        this.f = hd2Var;
        if (hd2Var.H == 2) {
            C(true);
        }
        this.d = context;
    }

    /* JADX WARN: Code restructure failed: missing block: B:130:0x0290, code lost:
    
        if (r2 == (r0.e.size() - 1)) goto L140;
     */
    /* JADX WARN: Code restructure failed: missing block: B:131:0x02e4, code lost:
    
        r0 = false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:142:0x02e2, code lost:
    
        r0 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:150:0x02b4, code lost:
    
        if (r2 == (r0.h.size() - 1)) goto L140;
     */
    /* JADX WARN: Code restructure failed: missing block: B:159:0x02e0, code lost:
    
        if (r2 == (r0.f.size() - 1)) goto L140;
     */
    /* JADX WARN: Code restructure failed: missing block: B:62:0x013e, code lost:
    
        if (r4 <= java.lang.Math.min((r8.x - pm.M(34.0f)) / 2.0f, (r8.x - pm.M(84.0f)) - r1.getTextView().getPaint().measureText(r2))) goto L53;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0143  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final void E(z89 z89Var, int i) {
        jd6 jd6Var;
        boolean z;
        int i2;
        int i3;
        String sb;
        int i4 = i;
        boolean z2 = this.e;
        LanguageSelectActivity languageSelectActivity = (LanguageSelectActivity) this.f;
        int i5 = z89Var.f;
        View view = z89Var.a;
        CharSequence charSequence = null;
        boolean z3 = true;
        if (i5 == 0) {
            if (!z2) {
                i4 -= languageSelectActivity.s;
            }
            zse zseVar = (zse) view;
            zseVar.c();
            if (z2) {
                jd6Var = (i4 < 0 || i4 >= languageSelectActivity.e.size()) ? null : (jd6) languageSelectActivity.e.get(i4);
            } else if (languageSelectActivity.h.isEmpty() || i4 < 0 || i4 >= languageSelectActivity.h.size()) {
                if (!languageSelectActivity.h.isEmpty()) {
                    i4 = sr2.l(1, i4, languageSelectActivity.h);
                }
                jd6Var = (i4 < 0 || i4 >= languageSelectActivity.f.size()) ? null : (jd6) languageSelectActivity.f.get(i4);
            } else {
                jd6Var = (jd6) languageSelectActivity.h.get(i4);
            }
            if (jd6Var != null) {
                boolean h = jd6Var.h();
                String str = jd6Var.a;
                if (h) {
                    zseVar.b(String.format("%1$s (%2$s)", str, md6.M0(2131748693, null)), jd6Var.b, !z);
                } else {
                    zseVar.b(str, jd6Var.b, !z);
                }
            }
            zseVar.setChecked(jd6Var == md6.D0().B);
            return;
        }
        switch (i5) {
            case 2:
                ase aseVar = (ase) view;
                View view2 = aseVar.e;
                TextView textView = aseVar.d;
                TextView textView2 = aseVar.c;
                boolean z4 = aseVar.L;
                boolean z5 = md6.a0;
                if (z4 != z5) {
                    aseVar.L = z5;
                    textView2.setGravity((z5 ? 5 : 3) | 16);
                    aseVar.removeView(textView2);
                    boolean z6 = md6.a0;
                    aseVar.addView(textView2, f2i.d(-1, -1.0f, (z6 ? 5 : 3) | 48, z6 ? 70.0f : aseVar.I, 0.0f, z6 ? aseVar.I : 70.0f, 0.0f));
                    textView.setGravity(md6.a0 ? 5 : 3);
                    aseVar.removeView(textView);
                    boolean z7 = md6.a0;
                    aseVar.addView(textView, f2i.d(-2, -2.0f, (z7 ? 5 : 3) | 48, z7 ? 64.0f : aseVar.I, 36.0f, z7 ? aseVar.I : 64.0f, 0.0f));
                    aseVar.removeView(view2);
                    aseVar.addView(view2, f2i.d(37, 20.0f, (md6.a0 ? 3 : 5) | 16, 22.0f, 0.0f, 22.0f, 0.0f));
                }
                i2 = languageSelectActivity.manualTranslationPosition;
                if (i4 != i2) {
                    i3 = languageSelectActivity.autoTranslationPosition;
                    if (i4 == i3) {
                        CharSequence M0 = md6.M0(2131744849, null);
                        boolean y = languageSelectActivity.getMessagesController().o4.y();
                        if (!languageSelectActivity.getMessagesController().o4.w() && !languageSelectActivity.getMessagesController().o4.y()) {
                            z3 = false;
                        }
                        aseVar.f(M0, y, z3);
                        aseVar.setCheckBoxIcon(languageSelectActivity.getUserConfig().p() ? 0 : R.drawable.permission_locked);
                        break;
                    }
                } else {
                    aseVar.f(md6.M0(2131744850, null), languageSelectActivity.getMessagesController().o4.w(), true);
                    aseVar.setCheckBoxIcon(0);
                    break;
                }
                break;
            case 3:
                ((bh5) view).setText(md6.M0(2131748696, null));
                break;
            case 4:
                tte tteVar = (tte) view;
                tteVar.d();
                HashSet i0 = re9.i0();
                String M02 = md6.M0(2131751281, null);
                try {
                    boolean[] zArr = new boolean[1];
                    if (i0.size() != 0) {
                        if (i0.size() != 1) {
                            Iterator it = i0.iterator();
                            StringBuilder sb2 = new StringBuilder();
                            Object[] objArr = true;
                            while (it.hasNext()) {
                                String str2 = (String) it.next();
                                if (objArr == false) {
                                    sb2.append(", ");
                                }
                                String B0 = qaf.B0(qaf.H0(str2, zArr, null));
                                if (B0 != null) {
                                    sb2.append(B0);
                                    objArr = false;
                                }
                            }
                            sb = sb2.toString();
                            try {
                                float measureText = tteVar.getValueTextView().getPaint().measureText(sb);
                                Point point = pm.q;
                                break;
                            } catch (Exception unused) {
                                break;
                            }
                        } else {
                            charSequence = qaf.B0(qaf.H0((String) i0.iterator().next(), zArr, null));
                        }
                    } else {
                        charSequence = "";
                    }
                } catch (Exception unused2) {
                }
                if (charSequence == null) {
                    charSequence = String.format(md6.J0(i0.size(), "Languages"), Integer.valueOf(i0.size()));
                }
                tteVar.c(M02, charSequence, true, false);
                break;
            case 5:
                ((tte) view).d();
                break;
            case 6:
                mse mseVar = (mse) view;
                qf1 qf1Var = mseVar.a;
                boolean z8 = mseVar.n;
                boolean z9 = md6.a0;
                if (z8 != z9) {
                    mseVar.n = z9;
                    qf1Var.setGravity(z9 ? 5 : 3);
                    FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) qf1Var.getLayoutParams();
                    layoutParams.gravity = (md6.a0 ? 5 : 3) | 48;
                    qf1Var.setLayoutParams(layoutParams);
                }
                if (i4 != 0) {
                    mseVar.setTopPadding(0);
                    mseVar.setBottomPadding(16);
                    break;
                } else {
                    mseVar.setText(md6.M0(2131743305, null));
                    mseVar.setTopPadding(11);
                    mseVar.setBottomPadding(16);
                    break;
                }
            case 7:
                wre wreVar = (wre) view;
                if (i4 != languageSelectActivity.n) {
                    wreVar.o(R.drawable.outline_ai_translate2, md6.M0(2131748686, null), false);
                    wreVar.setSubtitle(md6.M0(2131748685, null));
                    break;
                } else {
                    wreVar.o(R.drawable.msg2_speech, md6.M0(2131748679, null), languageSelectActivity.r >= 0);
                    wreVar.setSubtitle(md6.M0(2131744747, null));
                    break;
                }
        }
        return;
        charSequence = sb;
        if (charSequence == null) {
        }
        tteVar.c(M02, charSequence, true, false);
    }

    private final void F(z89 z89Var, int i) {
        String M0;
        dmc dmcVar;
        int i2;
        dmc dmcVar2;
        View view = z89Var.a;
        boolean z = this.e;
        v68 v68Var = (v68) this.f;
        HashMap hashMap = v68Var.Q;
        ArrayList arrayList = v68Var.p0;
        d78 d78Var = v68Var.t0;
        ArrayList arrayList2 = v68Var.P;
        int i3 = 1;
        r11 = true;
        boolean z2 = true;
        byte b = 0;
        switch (d(i)) {
            case 1:
                fwe.h(eve.X5, d78Var.getResourceProvider(), view);
                ((y68) view).updateColors();
                break;
            case 2:
                mse mseVar = (mse) view;
                mseVar.setFixedSize(0);
                if (i != v68Var.V) {
                    if (i != v68Var.d0) {
                        if (i == v68Var.k0) {
                            mseVar.setText(md6.M0(2131743091, null));
                            break;
                        }
                    } else {
                        mseVar.setText("");
                        mseVar.setFixedSize(12);
                        break;
                    }
                } else {
                    if (z) {
                        M0 = md6.M0(d78Var.a ? 2131752367 : 2131743103, null);
                    } else {
                        M0 = md6.M0(d78Var.a ? 2131752251 : 2131743085, null);
                    }
                    mseVar.setText(pm.I2(pm.S2(M0, -1, 0, new hu7(this, z ? 1 : 0), null), true));
                    break;
                }
                break;
            case 3:
                ((u68) view).updateColors();
                break;
            case 6:
                wre wreVar = (wre) view;
                wreVar.updateColors();
                fwe.h(eve.X5, d78Var.getResourceProvider(), wreVar);
                wreVar.updateColors();
                if (i == v68Var.c0) {
                    wreVar.k(md6.M0(d78Var.a ? 2131752253 : 2131743088, null), false);
                    break;
                }
                break;
            case 7:
                bh5 bh5Var = (bh5) view;
                if (i == v68Var.e0) {
                    bh5Var.c(md6.M0(2131743092, null), false);
                }
                fwe.h(eve.X5, d78Var.getResourceProvider(), bh5Var);
                break;
            case 8:
                n68 n68Var = (n68) view;
                int i4 = i - v68Var.f0;
                if (i4 >= 0 && i4 < arrayList.size()) {
                    kxc kxcVar = (kxc) arrayList.get(i4);
                    n68Var.a(i4, kxcVar);
                    ztb ztbVar = v68Var.r;
                    n68Var.b((ztbVar != null && ztbVar.collectible_id == kxcVar.id) || ((dmcVar = v68Var.s) != null && dmcVar.collectible_id == kxcVar.id), false);
                    n68Var.d.invalidate();
                    break;
                }
                break;
            case 10:
                v68Var.J = view;
                c78 c78Var = v68Var.I;
                arrayList2.clear();
                hashMap.clear();
                i2 = ((e) d78Var).currentAccount;
                ArrayList arrayList3 = nva.v(i2, false).I;
                arrayList2.add(md6.M0(2131749812, null));
                int i5 = 0;
                int i6 = 0;
                while (i5 < arrayList3.size()) {
                    cwc cwcVar = (cwc) arrayList3.get(i5);
                    if ((!z || (z == i3 && cwcVar.peer_color_available)) && cwcVar.availability_resale > 0) {
                        if (v68Var.O == cwcVar) {
                            i6 = arrayList2.size();
                        }
                        hashMap.put(Integer.valueOf(arrayList2.size()), cwcVar);
                        TextPaint textPaint = new TextPaint(i3);
                        textPaint.setTextSize(pm.M(14.0f));
                        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("x ");
                        pn pnVar = new pn(vci.b(cwcVar), textPaint.getFontMetricsInt());
                        pnVar.size = pm.M(14.0f);
                        spannableStringBuilder.setSpan(pnVar, 0, 1, 33);
                        spannableStringBuilder.append(cwcVar.title);
                        arrayList2.add(spannableStringBuilder);
                    }
                    i5++;
                    i3 = 1;
                }
                q68 q68Var = new q68(this, b);
                ArrayList arrayList4 = c78Var.f;
                boolean z3 = c78Var.O == 0;
                c78Var.O = 0;
                c78Var.h = q68Var;
                arrayList4.clear();
                arrayList4.addAll(arrayList2);
                c78Var.c.f();
                c78Var.a(i6, z3);
                v68Var.l(c78Var);
                view.post(new p68(v68Var, (byte) 2));
                break;
            case 11:
                ((t68) view).updateColors();
                break;
            case 12:
                b05 b05Var = (b05) view;
                int i7 = i - v68Var.f0;
                if (v68Var.N != null && i7 >= 0 && i7 < arrayList.size()) {
                    kxc kxcVar2 = (kxc) arrayList.get(i7);
                    b05Var.h(kxcVar2, false, false, false, true, false);
                    ztb ztbVar2 = v68Var.r;
                    if ((ztbVar2 == null || ztbVar2.collectible_id != kxcVar2.id) && ((dmcVar2 = v68Var.s) == null || dmcVar2.collectible_id != kxcVar2.id)) {
                        z2 = false;
                    }
                    b05Var.f(z2, false);
                    break;
                }
                break;
        }
    }

    @Override // z79
    public final boolean D(z89 z89Var) {
        jlb jlbVar;
        switch (this.c) {
            case 0:
                int i = z89Var.f;
                hd2 hd2Var = (hd2) this.f;
                mlb mlbVar = hd2Var.T;
                int i2 = hd2Var.H;
                klb klbVar = hd2Var.R;
                if (!hd2Var.x.creator || ((i2 != 0 && (i2 != 2 || !hd2Var.O)) || i != 4 || z89Var.b() != hd2Var.i0)) {
                    if (hd2Var.M) {
                        if ((i2 == 0 || i2 == 2) && i == 4) {
                            int b = z89Var.b();
                            if (b != hd2Var.a0) {
                                if (i2 != 2 || hd2Var.O) {
                                    if (b != hd2Var.b0) {
                                        if (b != hd2Var.c0) {
                                            if (b != hd2Var.d0) {
                                                if (b != hd2Var.e0) {
                                                    if (b != hd2Var.f0) {
                                                        if (b != hd2Var.g0) {
                                                            if (b != hd2Var.O0) {
                                                                if (b != hd2Var.h0) {
                                                                    if (b != hd2Var.i0) {
                                                                        if (b != hd2Var.j0) {
                                                                            if (b != hd2Var.k0) {
                                                                                if (b != hd2Var.l0) {
                                                                                    if (b != hd2Var.m0) {
                                                                                        if (b != hd2Var.q0) {
                                                                                            if (b != hd2Var.Y0) {
                                                                                                if (b != hd2Var.Z0) {
                                                                                                    if (b != hd2Var.a1) {
                                                                                                        if (b == hd2Var.r0) {
                                                                                                            break;
                                                                                                        }
                                                                                                    } else {
                                                                                                        break;
                                                                                                    }
                                                                                                } else {
                                                                                                    break;
                                                                                                }
                                                                                            } else {
                                                                                                break;
                                                                                            }
                                                                                        } else {
                                                                                            break;
                                                                                        }
                                                                                    } else {
                                                                                        break;
                                                                                    }
                                                                                } else if (klbVar.pin_messages) {
                                                                                    if (mlbVar != null && !mlbVar.pin_messages) {
                                                                                    }
                                                                                }
                                                                            } else {
                                                                                break;
                                                                            }
                                                                        } else {
                                                                            break;
                                                                        }
                                                                    } else {
                                                                        break;
                                                                    }
                                                                } else {
                                                                    break;
                                                                }
                                                            } else {
                                                                break;
                                                            }
                                                        } else {
                                                            break;
                                                        }
                                                    } else {
                                                        break;
                                                    }
                                                } else {
                                                    break;
                                                }
                                            } else {
                                                break;
                                            }
                                        } else {
                                            break;
                                        }
                                    } else if (klbVar.change_info) {
                                        if (mlbVar != null && !mlbVar.change_info && !hd2Var.I) {
                                        }
                                    }
                                }
                            } else if (!klbVar.add_admins && ((jlbVar = hd2Var.x) == null || !jlbVar.creator)) {
                            }
                        }
                        if (i == 3 || i == 1 || i == 5 || i == 8 || i == 11) {
                        }
                    }
                }
                break;
            case 1:
                int i3 = z89Var.f;
                if (i3 == 0 || i3 == 4 || i3 == 5 || i3 == 2 || i3 == 7) {
                    break;
                }
            case 2:
                int i4 = z89Var.f;
                if (i4 == 3 || i4 == 6 || i4 == 8 || i4 == 12) {
                    break;
                }
                break;
            default:
                if (z89Var.f == 0) {
                    break;
                }
                break;
        }
        return true;
    }

    /* JADX WARN: Code restructure failed: missing block: B:31:0x0053, code lost:
    
        if (r3.p0() != false) goto L28;
     */
    /* JADX WARN: Type inference failed for: r4v3, types: [boolean, int] */
    @Override // d89
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int b() {
        int i;
        byte b = this.c;
        Object obj = this.f;
        switch (b) {
            case 0:
                return ((hd2) obj).Z;
            case 1:
                LanguageSelectActivity languageSelectActivity = (LanguageSelectActivity) obj;
                if (this.e) {
                    ArrayList arrayList = languageSelectActivity.e;
                    if (arrayList != null) {
                        return arrayList.size();
                    }
                    return 0;
                }
                languageSelectActivity.s0();
                ?? Y = DictationAsr.Y();
                int i2 = Y;
                if (languageSelectActivity.p0()) {
                    i2 = Y + 1;
                }
                if (!DictationAsr.Y()) {
                    i = i2;
                    break;
                }
                i = i2 + 1;
                int size = languageSelectActivity.f.size() + i + 1;
                return !languageSelectActivity.h.isEmpty() ? size + languageSelectActivity.h.size() + 1 : size;
            case 2:
                return ((v68) obj).o0;
            default:
                re9 re9Var = (re9) obj;
                if (!this.e) {
                    return re9Var.h.size() + (re9Var.e < 0 ? 0 : 1);
                }
                ArrayList arrayList2 = re9Var.f;
                if (arrayList2 != null) {
                    return arrayList2.size();
                }
                return 0;
        }
    }

    @Override // d89
    public final long c(int i) {
        switch (this.c) {
            case 0:
                hd2 hd2Var = (hd2) this.f;
                if (hd2Var.H != 2) {
                    return -1L;
                }
                if (i == hd2Var.a0) {
                    return 1L;
                }
                if (i == hd2Var.b0) {
                    return 2L;
                }
                if (i == hd2Var.c0) {
                    return 3L;
                }
                if (i == hd2Var.f0) {
                    return 4L;
                }
                if (i == hd2Var.g0) {
                    return 5L;
                }
                if (i == hd2Var.h0) {
                    return 6L;
                }
                if (i == hd2Var.i0) {
                    return 7L;
                }
                if (i == hd2Var.j0) {
                    return 8L;
                }
                if (i == hd2Var.k0) {
                    return 9L;
                }
                if (i == hd2Var.l0) {
                    return 10L;
                }
                if (i == hd2Var.s0) {
                    return 11L;
                }
                if (i == hd2Var.t0) {
                    return 12L;
                }
                if (i == hd2Var.u0) {
                    return 13L;
                }
                if (i == hd2Var.v0) {
                    return 14L;
                }
                if (i == hd2Var.w0) {
                    return 15L;
                }
                if (i == hd2Var.x0) {
                    return 16L;
                }
                if (i == hd2Var.y0) {
                    return 17L;
                }
                if (i == hd2Var.z0) {
                    return 18L;
                }
                if (i == hd2Var.A0) {
                    return 19L;
                }
                if (i == hd2Var.C0) {
                    return 20L;
                }
                if (i == hd2Var.F0) {
                    return 21L;
                }
                if (i == hd2Var.L0) {
                    return 22L;
                }
                if (i == hd2Var.M0) {
                    return 23L;
                }
                if (i == hd2Var.N0) {
                    return 24L;
                }
                if (i == hd2Var.O0) {
                    return 25L;
                }
                if (i == hd2Var.P0) {
                    return 26L;
                }
                if (i == hd2Var.Q0) {
                    return 27L;
                }
                if (i == hd2Var.B0) {
                    return 28L;
                }
                if (i == hd2Var.q0) {
                    return 29L;
                }
                if (i == hd2Var.G0) {
                    return 30L;
                }
                if (i == hd2Var.I0) {
                    return 31L;
                }
                if (i == hd2Var.H0) {
                    return 32L;
                }
                if (i == hd2Var.J0) {
                    return 33L;
                }
                if (i == hd2Var.K0) {
                    return 34L;
                }
                if (i == hd2Var.D0) {
                    return 35L;
                }
                if (i == hd2Var.R0) {
                    return 36L;
                }
                if (i == hd2Var.T0) {
                    return 37L;
                }
                if (i == hd2Var.U0) {
                    return 38L;
                }
                if (i == hd2Var.V0) {
                    return 39L;
                }
                if (i == hd2Var.W0) {
                    return 40L;
                }
                if (i == hd2Var.Y0) {
                    return 41L;
                }
                if (i == hd2Var.Z0) {
                    return 42L;
                }
                if (i == hd2Var.a1) {
                    return 43L;
                }
                if (i == hd2Var.d0) {
                    return 44L;
                }
                if (i == hd2Var.m0) {
                    return 45L;
                }
                if (i == hd2Var.n0) {
                    return 46L;
                }
                if (i == hd2Var.o0) {
                    return 47L;
                }
                if (i == hd2Var.p0) {
                    return 48L;
                }
                if (i == hd2Var.r0) {
                    return 49L;
                }
                return i == hd2Var.e0 ? 50L : 0L;
            default:
                return super.c(i);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:98:0x00d9, code lost:
    
        if (r0 != ((r13.f.size() + r13.h.size()) + 1)) goto L88;
     */
    @Override // d89
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int d(int i) {
        int i2;
        byte b = this.c;
        Object obj = this.f;
        switch (b) {
            case 0:
                hd2 hd2Var = (hd2) obj;
                if (i == hd2Var.L0 || i == hd2Var.N0 || i == hd2Var.M0 || i == hd2Var.F0 || i == hd2Var.G0 || i == hd2Var.I0 || i == hd2Var.H0 || i == hd2Var.K0 || i == hd2Var.J0 || i == hd2Var.n0 || i == hd2Var.T0 || i == hd2Var.U0 || i == hd2Var.V0 || i == hd2Var.Y0 || i == hd2Var.Z0 || i == hd2Var.a1) {
                    return 10;
                }
                if (i == hd2Var.D0 || i == hd2Var.R0 || i == hd2Var.W0) {
                    return 9;
                }
                if (i == 0) {
                    return 0;
                }
                if (i == 1 || i == hd2Var.s0 || i == hd2Var.u0 || i == hd2Var.P0 || i == hd2Var.w0) {
                    return 5;
                }
                if (i == 2 || i == hd2Var.y0) {
                    return 3;
                }
                if (i == hd2Var.b0 || i == hd2Var.c0 || i == hd2Var.d0 || i == hd2Var.f0 || i == hd2Var.g0 || i == hd2Var.h0 || i == hd2Var.j0 || i == hd2Var.k0 || i == hd2Var.l0 || i == hd2Var.m0 || i == hd2Var.C0 || i == hd2Var.i0 || i == hd2Var.O0 || i == hd2Var.a0 || i == hd2Var.q0 || i == hd2Var.o0 || i == hd2Var.r0 || i == hd2Var.e0) {
                    return 4;
                }
                if (i == hd2Var.v0 || i == hd2Var.A0 || i == hd2Var.p0) {
                    return 1;
                }
                if (i == hd2Var.Q0) {
                    return 6;
                }
                if (i == hd2Var.z0) {
                    return 11;
                }
                return i == hd2Var.B0 ? 8 : 2;
            case 1:
                LanguageSelectActivity languageSelectActivity = (LanguageSelectActivity) obj;
                if (!this.e) {
                    languageSelectActivity.s0();
                    if (languageSelectActivity.n >= 0) {
                        i2 = i - 1;
                        if (i == 0) {
                            return 7;
                        }
                    } else {
                        i2 = i;
                    }
                    if (languageSelectActivity.r >= 0) {
                        int i3 = i2 - 1;
                        if (i2 == 0) {
                            return 7;
                        }
                        i2 = i3;
                    }
                    if (DictationAsr.Y() || languageSelectActivity.p0()) {
                        int i4 = i2 - 1;
                        if (i2 != 0) {
                            i2 = i4;
                        }
                        return 1;
                    }
                    int i5 = i2 - 1;
                    if (i2 == 0) {
                        return 3;
                    }
                    if (!languageSelectActivity.h.isEmpty()) {
                        if (i5 != languageSelectActivity.h.size()) {
                            break;
                        }
                        return 1;
                    }
                    if (!languageSelectActivity.h.isEmpty() || i5 != languageSelectActivity.f.size()) {
                        languageSelectActivity.s = i - i5;
                    }
                    return 1;
                }
                return 0;
            case 2:
                v68 v68Var = (v68) obj;
                if (i != v68Var.V && i != v68Var.k0 && i != v68Var.a0 && i != v68Var.d0) {
                    if (i == v68Var.U) {
                        return 1;
                    }
                    if (i == v68Var.W) {
                        return 3;
                    }
                    if (i == v68Var.b0) {
                        return 5;
                    }
                    if (i == v68Var.c0) {
                        return 6;
                    }
                    if (i == v68Var.l0) {
                        return 10;
                    }
                    if (i == v68Var.m0) {
                        return 11;
                    }
                    if (i == v68Var.e0) {
                        return 7;
                    }
                    if (i >= v68Var.f0 && i < v68Var.g0) {
                        return v68Var.O == null ? 8 : 12;
                    }
                    if (i >= v68Var.h0 && i < v68Var.i0) {
                        return 9;
                    }
                    if (i == v68Var.o0 - 1 || i == v68Var.n0) {
                        return 4;
                    }
                }
                return 2;
            default:
                return (this.e || i != ((re9) obj).e) ? 0 : 1;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:17:0x003d, code lost:
    
        if (r34 == (r5.f.size() - 1)) goto L27;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x0066, code lost:
    
        r0 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x0064, code lost:
    
        if (r0 == (r5.h.size() - 1)) goto L27;
     */
    /* JADX WARN: Removed duplicated region for block: B:336:0x09c5  */
    /* JADX WARN: Removed duplicated region for block: B:613:0x0778  */
    /* JADX WARN: Type inference failed for: r3v120, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r3v126, types: [boolean, int] */
    @Override // d89
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void t(z89 z89Var, int i) {
        int i2;
        boolean z;
        boolean z2;
        byte b = this.c;
        r4 = null;
        r4 = null;
        r4 = null;
        ybf ybfVar = null;
        Object obj = this.f;
        switch (b) {
            case 0:
                hd2 hd2Var = (hd2) obj;
                boolean z3 = hd2Var.Y;
                boolean z4 = hd2Var.J;
                boolean z5 = hd2Var.I;
                w8d w8dVar = hd2Var.w;
                klb klbVar = hd2Var.R;
                int i3 = hd2Var.H;
                klb klbVar2 = hd2Var.Q;
                mlb mlbVar = hd2Var.T;
                int i4 = z89Var.f;
                View view = z89Var.a;
                switch (i4) {
                    case 0:
                        ((uhf) view).a(i3 == 2 ? md6.L0(2131753111) : null, w8dVar);
                        break;
                    case 1:
                        mse mseVar = (mse) view;
                        if (i != hd2Var.p0) {
                            if (i != hd2Var.v0) {
                                if (i == hd2Var.A0) {
                                    mseVar.setText(i3 == 0 ? md6.Z(2131751229, (hif.D(w8dVar) && hd2Var.x.creator) ? md6.L0(2131752356) : md6.L0(2131752457)) : md6.Z(2131751199, hif.r(w8dVar)));
                                    break;
                                }
                            } else {
                                mseVar.setText(md6.L0(2131751248));
                                break;
                            }
                        } else {
                            mseVar.setText(md6.L0(2131751232));
                            break;
                        }
                        break;
                    case 2:
                        tte tteVar = (tte) view;
                        if (i != hd2Var.t0) {
                            if (i == hd2Var.x0) {
                                TextView textView = tteVar.getTextView();
                                int i5 = eve.A6;
                                fwe.X(textView, i5, null);
                                tteVar.setTag(Integer.valueOf(i5));
                                if (!z5) {
                                    tteVar.b(md6.L0(2131751238), false);
                                    break;
                                } else {
                                    tteVar.b(md6.L0(2131751245), false);
                                    break;
                                }
                            }
                        } else {
                            TextView textView2 = tteVar.getTextView();
                            int i6 = eve.j7;
                            fwe.X(textView2, i6, null);
                            tteVar.setTag(Integer.valueOf(i6));
                            if (i3 != 0) {
                                if (i3 == 1) {
                                    tteVar.b(md6.L0(2131743075), false);
                                    break;
                                }
                            } else {
                                tteVar.b(md6.L0(2131751228), false);
                                break;
                            }
                        }
                        break;
                    case 3:
                        bh5 bh5Var = (bh5) view;
                        if (i != 2) {
                            if (i == hd2Var.y0) {
                                bh5Var.setText(md6.L0(2131751230));
                                break;
                            }
                        } else if (i3 != 2 && (w8dVar == null || !w8dVar.bot)) {
                            if (i3 != 0) {
                                if (i3 == 1) {
                                    bh5Var.setText(md6.L0(2131743074));
                                    break;
                                }
                            } else {
                                bh5Var.setText(md6.L0(2131751212));
                                break;
                            }
                        } else {
                            bh5Var.setText(md6.L0(2131752932));
                            break;
                        }
                        break;
                    case 4:
                    case 9:
                        final zre zreVar = (zre) view;
                        boolean z6 = i3 != 2 || hd2Var.O;
                        jlb jlbVar = hd2Var.x;
                        boolean z7 = jlbVar != null && jlbVar.creator;
                        if (i == hd2Var.D0) {
                            mlb mlbVar2 = hd2Var.S;
                            int i7 = (mlbVar2.send_photos || mlbVar.send_photos) ? 0 : 1;
                            if (!mlbVar2.send_videos && !mlbVar.send_videos) {
                                i7++;
                            }
                            if (!mlbVar2.send_stickers && !mlbVar.send_stickers) {
                                i7++;
                            }
                            if (!mlbVar2.send_audios && !mlbVar.send_audios) {
                                i7++;
                            }
                            if (!mlbVar2.send_docs && !mlbVar.send_docs) {
                                i7++;
                            }
                            if (!mlbVar2.send_voices && !mlbVar.send_voices) {
                                i7++;
                            }
                            if (!mlbVar2.send_roundvideos && !mlbVar.send_roundvideos) {
                                i7++;
                            }
                            if (!mlbVar2.embed_links && !mlbVar.embed_links && !mlbVar2.send_plain && !mlbVar.send_plain) {
                                i7++;
                            }
                            if (!mlbVar2.send_polls && !mlbVar.send_polls) {
                                i7++;
                            }
                            if (!mlbVar2.send_reactions && !mlbVar.send_reactions) {
                                i7++;
                            }
                            zreVar.d(md6.M0(2131743041, null), i7 > 0, true, true);
                            Locale locale = Locale.US;
                            final byte b2 = 0;
                            zreVar.a(new Runnable(this) { // from class: fd2
                                public final /* synthetic */ gd2 b;

                                {
                                    this.b = this;
                                }

                                @Override // java.lang.Runnable
                                public final void run() {
                                    byte b3 = b2;
                                    zre zreVar2 = zreVar;
                                    gd2 gd2Var = this.b;
                                    switch (b3) {
                                        case 0:
                                            hd2 hd2Var2 = (hd2) gd2Var.f;
                                            if (zreVar2.isEnabled()) {
                                                if (!hd2Var2.h0()) {
                                                    boolean z8 = zreVar2.d.h;
                                                    zreVar2.setChecked(!z8);
                                                    mlb mlbVar3 = hd2Var2.S;
                                                    mlbVar3.send_media = z8;
                                                    mlbVar3.send_photos = z8;
                                                    mlbVar3.send_videos = z8;
                                                    mlbVar3.send_stickers = z8;
                                                    mlbVar3.send_gifs = z8;
                                                    mlbVar3.send_games = z8;
                                                    mlbVar3.send_inline = z8;
                                                    mlbVar3.send_audios = z8;
                                                    mlbVar3.send_docs = z8;
                                                    mlbVar3.send_voices = z8;
                                                    mlbVar3.send_roundvideos = z8;
                                                    mlbVar3.embed_links = z8;
                                                    mlbVar3.send_polls = z8;
                                                    mlbVar3.send_reactions = z8;
                                                    pm.a4(hd2Var2.b);
                                                    break;
                                                } else {
                                                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(hd2Var2.getParentActivity());
                                                    String M0 = md6.M0(2131743070, null);
                                                    bf bfVar = alertDialog$Builder.a;
                                                    bfVar.V = M0;
                                                    bfVar.X = md6.M0(2131743068, null);
                                                    alertDialog$Builder.j(md6.M0(2131747363, null), null);
                                                    bfVar.show();
                                                    break;
                                                }
                                            }
                                            break;
                                        case 1:
                                            if (zreVar2.isEnabled()) {
                                                boolean z9 = zreVar2.d.h;
                                                zreVar2.setChecked(z9);
                                                hd2 hd2Var3 = (hd2) gd2Var.f;
                                                klb klbVar3 = hd2Var3.Q;
                                                boolean z10 = !z9;
                                                klbVar3.post_messages = z10;
                                                klbVar3.edit_messages = z10;
                                                klbVar3.delete_messages = z10;
                                                pm.a4(hd2Var3.b);
                                                break;
                                            }
                                            break;
                                        default:
                                            if (zreVar2.isEnabled()) {
                                                boolean z11 = zreVar2.d.h;
                                                zreVar2.setChecked(z11);
                                                hd2 hd2Var4 = (hd2) gd2Var.f;
                                                klb klbVar4 = hd2Var4.Q;
                                                boolean z12 = !z11;
                                                klbVar4.post_stories = z12;
                                                klbVar4.edit_stories = z12;
                                                klbVar4.delete_stories = z12;
                                                pm.a4(hd2Var4.b);
                                                break;
                                            }
                                            break;
                                    }
                                }
                            }, op1.o(i7, "/10"), !hd2Var.E0);
                            zreVar.setIcon(hd2Var.h0() ? R.drawable.permission_locked : 0);
                        } else {
                            boolean z8 = z6;
                            if (i == hd2Var.R0) {
                                ?? r3 = klbVar2.post_messages;
                                int i8 = r3;
                                if (klbVar2.edit_messages) {
                                    i8 = r3 + 1;
                                }
                                int i9 = i8;
                                if (klbVar2.delete_messages) {
                                    i9 = i8 + 1;
                                }
                                zreVar.d(md6.M0(2131752313, null), i9 > 0, true, true);
                                Locale locale2 = Locale.US;
                                final byte b3 = 1;
                                zreVar.a(new Runnable(this) { // from class: fd2
                                    public final /* synthetic */ gd2 b;

                                    {
                                        this.b = this;
                                    }

                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        byte b32 = b3;
                                        zre zreVar2 = zreVar;
                                        gd2 gd2Var = this.b;
                                        switch (b32) {
                                            case 0:
                                                hd2 hd2Var2 = (hd2) gd2Var.f;
                                                if (zreVar2.isEnabled()) {
                                                    if (!hd2Var2.h0()) {
                                                        boolean z82 = zreVar2.d.h;
                                                        zreVar2.setChecked(!z82);
                                                        mlb mlbVar3 = hd2Var2.S;
                                                        mlbVar3.send_media = z82;
                                                        mlbVar3.send_photos = z82;
                                                        mlbVar3.send_videos = z82;
                                                        mlbVar3.send_stickers = z82;
                                                        mlbVar3.send_gifs = z82;
                                                        mlbVar3.send_games = z82;
                                                        mlbVar3.send_inline = z82;
                                                        mlbVar3.send_audios = z82;
                                                        mlbVar3.send_docs = z82;
                                                        mlbVar3.send_voices = z82;
                                                        mlbVar3.send_roundvideos = z82;
                                                        mlbVar3.embed_links = z82;
                                                        mlbVar3.send_polls = z82;
                                                        mlbVar3.send_reactions = z82;
                                                        pm.a4(hd2Var2.b);
                                                        break;
                                                    } else {
                                                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(hd2Var2.getParentActivity());
                                                        String M0 = md6.M0(2131743070, null);
                                                        bf bfVar = alertDialog$Builder.a;
                                                        bfVar.V = M0;
                                                        bfVar.X = md6.M0(2131743068, null);
                                                        alertDialog$Builder.j(md6.M0(2131747363, null), null);
                                                        bfVar.show();
                                                        break;
                                                    }
                                                }
                                                break;
                                            case 1:
                                                if (zreVar2.isEnabled()) {
                                                    boolean z9 = zreVar2.d.h;
                                                    zreVar2.setChecked(z9);
                                                    hd2 hd2Var3 = (hd2) gd2Var.f;
                                                    klb klbVar3 = hd2Var3.Q;
                                                    boolean z10 = !z9;
                                                    klbVar3.post_messages = z10;
                                                    klbVar3.edit_messages = z10;
                                                    klbVar3.delete_messages = z10;
                                                    pm.a4(hd2Var3.b);
                                                    break;
                                                }
                                                break;
                                            default:
                                                if (zreVar2.isEnabled()) {
                                                    boolean z11 = zreVar2.d.h;
                                                    zreVar2.setChecked(z11);
                                                    hd2 hd2Var4 = (hd2) gd2Var.f;
                                                    klb klbVar4 = hd2Var4.Q;
                                                    boolean z12 = !z11;
                                                    klbVar4.post_stories = z12;
                                                    klbVar4.edit_stories = z12;
                                                    klbVar4.delete_stories = z12;
                                                    pm.a4(hd2Var4.b);
                                                    break;
                                                }
                                                break;
                                        }
                                    }
                                }, op1.o(i9, "/3"), !hd2Var.S0);
                            } else if (i == hd2Var.W0) {
                                ?? r32 = klbVar2.post_stories;
                                int i10 = r32;
                                if (klbVar2.edit_stories) {
                                    i10 = r32 + 1;
                                }
                                int i11 = i10;
                                if (klbVar2.delete_stories) {
                                    i11 = i10 + 1;
                                }
                                zreVar.d(md6.L0(2131752312), i11 > 0, true, true);
                                Locale locale3 = Locale.US;
                                final byte b4 = 2;
                                zreVar.a(new Runnable(this) { // from class: fd2
                                    public final /* synthetic */ gd2 b;

                                    {
                                        this.b = this;
                                    }

                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        byte b32 = b4;
                                        zre zreVar2 = zreVar;
                                        gd2 gd2Var = this.b;
                                        switch (b32) {
                                            case 0:
                                                hd2 hd2Var2 = (hd2) gd2Var.f;
                                                if (zreVar2.isEnabled()) {
                                                    if (!hd2Var2.h0()) {
                                                        boolean z82 = zreVar2.d.h;
                                                        zreVar2.setChecked(!z82);
                                                        mlb mlbVar3 = hd2Var2.S;
                                                        mlbVar3.send_media = z82;
                                                        mlbVar3.send_photos = z82;
                                                        mlbVar3.send_videos = z82;
                                                        mlbVar3.send_stickers = z82;
                                                        mlbVar3.send_gifs = z82;
                                                        mlbVar3.send_games = z82;
                                                        mlbVar3.send_inline = z82;
                                                        mlbVar3.send_audios = z82;
                                                        mlbVar3.send_docs = z82;
                                                        mlbVar3.send_voices = z82;
                                                        mlbVar3.send_roundvideos = z82;
                                                        mlbVar3.embed_links = z82;
                                                        mlbVar3.send_polls = z82;
                                                        mlbVar3.send_reactions = z82;
                                                        pm.a4(hd2Var2.b);
                                                        break;
                                                    } else {
                                                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(hd2Var2.getParentActivity());
                                                        String M0 = md6.M0(2131743070, null);
                                                        bf bfVar = alertDialog$Builder.a;
                                                        bfVar.V = M0;
                                                        bfVar.X = md6.M0(2131743068, null);
                                                        alertDialog$Builder.j(md6.M0(2131747363, null), null);
                                                        bfVar.show();
                                                        break;
                                                    }
                                                }
                                                break;
                                            case 1:
                                                if (zreVar2.isEnabled()) {
                                                    boolean z9 = zreVar2.d.h;
                                                    zreVar2.setChecked(z9);
                                                    hd2 hd2Var3 = (hd2) gd2Var.f;
                                                    klb klbVar3 = hd2Var3.Q;
                                                    boolean z10 = !z9;
                                                    klbVar3.post_messages = z10;
                                                    klbVar3.edit_messages = z10;
                                                    klbVar3.delete_messages = z10;
                                                    pm.a4(hd2Var3.b);
                                                    break;
                                                }
                                                break;
                                            default:
                                                if (zreVar2.isEnabled()) {
                                                    boolean z11 = zreVar2.d.h;
                                                    zreVar2.setChecked(z11);
                                                    hd2 hd2Var4 = (hd2) gd2Var.f;
                                                    klb klbVar4 = hd2Var4.Q;
                                                    boolean z12 = !z11;
                                                    klbVar4.post_stories = z12;
                                                    klbVar4.edit_stories = z12;
                                                    klbVar4.delete_stories = z12;
                                                    pm.a4(hd2Var4.b);
                                                    break;
                                                }
                                                break;
                                        }
                                    }
                                }, op1.o(i11, "/3"), !hd2Var.X0);
                            } else if (i == hd2Var.a0) {
                                zreVar.c(md6.L0(2131748302), hd2Var.O, true);
                                zreVar.setIcon((klbVar.add_admins || z7) ? 0 : R.drawable.permission_locked);
                            } else if (i == hd2Var.b0) {
                                if (i3 == 0 || i3 == 2) {
                                    if (z4) {
                                        zreVar.c(md6.L0(2131751890), z8 && klbVar2.change_info, true);
                                    } else if (z5) {
                                        zreVar.c(md6.L0(2131751247), z8 && klbVar2.change_info, true);
                                    } else {
                                        zreVar.c(md6.L0(2131751246), (z8 && klbVar2.change_info) || !mlbVar.change_info, true);
                                    }
                                    i2 = 2;
                                    if (i3 == 2) {
                                        zreVar.setIcon((klbVar.change_info || z7) ? 0 : R.drawable.permission_locked);
                                    }
                                    if (i3 == i2 && i == hd2Var.C0) {
                                        zreVar.setEnabled((hd2Var.S.view_messages || mlbVar.view_messages) ? false : true);
                                        break;
                                    }
                                } else if (i3 == 1) {
                                    zreVar.c(md6.L0(z4 ? 2131751890 : 2131743067), (hd2Var.S.change_info || mlbVar.change_info) ? false : true, hd2Var.q0 != -1);
                                    zreVar.setIcon(mlbVar.change_info ? R.drawable.permission_locked : 0);
                                }
                            } else if (i == hd2Var.c0) {
                                zreVar.c(md6.L0(2131751235), z8 && klbVar2.post_messages, true);
                                i2 = 2;
                                if (i3 == 2) {
                                    zreVar.setIcon((klbVar.post_messages || z7) ? 0 : R.drawable.permission_locked);
                                }
                                if (i3 == i2) {
                                }
                            } else if (i == hd2Var.e0) {
                                if (hif.v(w8dVar)) {
                                    zreVar.c(md6.L0(z5 ? 2131751250 : 2131751249), z8 && klbVar2.manage_welcome_messages, true);
                                } else {
                                    zreVar.c(md6.L0(2131751213), z8 && klbVar2.manage_welcome_messages, true);
                                }
                                i2 = 2;
                                if (i3 == 2) {
                                    zreVar.setIcon((klbVar.manage_welcome_messages || z7) ? 0 : R.drawable.permission_locked);
                                }
                                if (i3 == i2) {
                                }
                            } else if (i == hd2Var.d0) {
                                zreVar.c(md6.L0(2131751237), z8 && klbVar2.manage_direct_messages, true);
                                i2 = 2;
                                if (i3 == 2) {
                                    zreVar.setIcon((klbVar.manage_direct_messages || z7) ? 0 : R.drawable.permission_locked);
                                }
                                if (i3 == i2) {
                                }
                            } else if (i == hd2Var.f0) {
                                zreVar.c(md6.L0(2131751242), z8 && klbVar2.edit_messages, true);
                                i2 = 2;
                                if (i3 == 2) {
                                    zreVar.setIcon((klbVar.edit_messages || z7) ? 0 : R.drawable.permission_locked);
                                }
                                if (i3 == i2) {
                                }
                            } else if (i == hd2Var.g0) {
                                if (z5) {
                                    zreVar.c(md6.L0(2131751244), z8 && klbVar2.delete_messages, true);
                                } else {
                                    zreVar.c(md6.L0(2131751239), z8 && klbVar2.delete_messages, true);
                                }
                                i2 = 2;
                                if (i3 == 2) {
                                    zreVar.setIcon((klbVar.delete_messages || z7) ? 0 : R.drawable.permission_locked);
                                }
                                if (i3 == i2) {
                                }
                            } else if (i == hd2Var.h0) {
                                zreVar.c(md6.L0(2131751254), z8 && klbVar2.add_admins, (hd2Var.j0 != -1 && z5) || hd2Var.i0 != -1);
                                i2 = 2;
                                if (i3 == 2) {
                                    zreVar.setIcon((klbVar.add_admins || z7) ? 0 : R.drawable.permission_locked);
                                }
                                if (i3 == i2) {
                                }
                            } else if (i == hd2Var.i0) {
                                zreVar.c(md6.L0(2131751226), z8 && klbVar2.anonymous, hd2Var.q0 != -1 || z3);
                                i2 = 2;
                                if (i3 == 2) {
                                    zreVar.setIcon((klbVar.anonymous || z7) ? 0 : R.drawable.permission_locked);
                                }
                                if (i3 == i2) {
                                }
                            } else if (i == hd2Var.o0) {
                                String L0 = md6.L0(2131751233);
                                nlb nlbVar = hd2Var.y;
                                if (nlbVar != null && w8dVar != null) {
                                    if ((hd2Var.r ? hd2Var.n : nlbVar.guard_bot_id) == w8dVar.id) {
                                        z = true;
                                        zreVar.c(L0, z, false);
                                        i2 = 2;
                                        if (i3 == 2) {
                                            zreVar.setIcon(0);
                                        }
                                        if (i3 == i2) {
                                        }
                                    }
                                }
                                z = false;
                                zreVar.c(L0, z, false);
                                i2 = 2;
                                if (i3 == 2) {
                                }
                                if (i3 == i2) {
                                }
                            } else if (i == hd2Var.j0) {
                                zreVar.c(md6.L0(z4 ? 2131751891 : 2131751251), z8 && klbVar2.ban_users, !z4);
                                i2 = 2;
                                if (i3 == 2) {
                                    zreVar.setIcon((klbVar.ban_users || z7) ? 0 : R.drawable.permission_locked);
                                }
                                if (i3 == i2) {
                                }
                            } else if (i == hd2Var.r0) {
                                zreVar.c(md6.L0(2131751889), z8 && klbVar2.manage_linked_peers, true);
                                i2 = 2;
                                if (i3 == 2) {
                                    zreVar.setIcon((klbVar.manage_linked_peers || z7) ? 0 : R.drawable.permission_locked);
                                }
                                if (i3 == i2) {
                                }
                            } else if (i == hd2Var.O0) {
                                zreVar.c(md6.L0(2131744309), z8 && klbVar2.manage_call, true);
                                i2 = 2;
                                if (i3 == 2) {
                                    zreVar.setIcon((klbVar.manage_call || z7) ? 0 : R.drawable.permission_locked);
                                }
                                if (i3 == i2) {
                                }
                            } else if (i == hd2Var.q0) {
                                if (i3 == 0) {
                                    zreVar.c(md6.L0(2131748298), z8 && klbVar2.manage_topics, z3);
                                } else if (i3 == 1) {
                                    zreVar.c(md6.L0(2131751623), (hd2Var.S.manage_topics || mlbVar.manage_topics) ? false : true, z3);
                                    zreVar.setIcon(mlbVar.manage_topics ? R.drawable.permission_locked : 0);
                                } else {
                                    i2 = 2;
                                    if (i3 == 2) {
                                        zreVar.c(md6.L0(2131748298), z8 && klbVar2.manage_topics, z3);
                                        zreVar.setIcon((klbVar.manage_topics || z7) ? 0 : R.drawable.permission_locked);
                                    }
                                    if (i3 == i2) {
                                    }
                                }
                            } else if (i == hd2Var.k0) {
                                if (i3 == 0) {
                                    if (lc2.P(3, jlbVar)) {
                                        zreVar.c(md6.L0(2131751253), klbVar2.invite_users, true);
                                    } else {
                                        zreVar.c(md6.L0(2131751252), klbVar2.invite_users, true);
                                    }
                                } else if (i3 == 1) {
                                    zreVar.c(md6.L0(2131743062), (hd2Var.S.invite_users || mlbVar.invite_users) ? false : true, true);
                                    zreVar.setIcon(mlbVar.invite_users ? R.drawable.permission_locked : 0);
                                } else {
                                    i2 = 2;
                                    if (i3 == 2) {
                                        zreVar.c(md6.L0(2131751252), z8 && klbVar2.invite_users, true);
                                        zreVar.setIcon((klbVar.invite_users || z7) ? 0 : R.drawable.permission_locked);
                                    }
                                    if (i3 == i2) {
                                    }
                                }
                            } else if (i == hd2Var.l0) {
                                if (i3 == 0 || i3 == 2) {
                                    zreVar.c(md6.L0(2131751236), (z8 && klbVar2.pin_messages) || !mlbVar.pin_messages, true);
                                    i2 = 2;
                                    if (i3 == 2) {
                                        zreVar.setIcon((klbVar.pin_messages || z7) ? 0 : R.drawable.permission_locked);
                                    }
                                    if (i3 == i2) {
                                    }
                                } else if (i3 == 1) {
                                    zreVar.c(md6.L0(2131743043), (hd2Var.S.pin_messages || mlbVar.pin_messages) ? false : true, true);
                                    zreVar.setIcon(mlbVar.pin_messages ? R.drawable.permission_locked : 0);
                                }
                            } else if (i == hd2Var.m0) {
                                if (i3 == 0 || i3 == 2) {
                                    zreVar.c(md6.L0(2131751240), z8 && klbVar2.manage_ranks, true);
                                    i2 = 2;
                                    if (i3 == 2) {
                                        zreVar.setIcon((klbVar.manage_ranks || z7) ? 0 : R.drawable.permission_locked);
                                    }
                                    if (i3 == i2) {
                                    }
                                } else if (i3 == 1) {
                                    zreVar.c(md6.L0(2131743064), (hd2Var.S.edit_rank || mlbVar.edit_rank) ? false : true, true);
                                    zreVar.setIcon(mlbVar.edit_rank ? R.drawable.permission_locked : 0);
                                }
                            } else if (i == hd2Var.C0) {
                                zreVar.c(md6.L0(2131743042), (hd2Var.S.send_plain || mlbVar.send_plain) ? false : true, true);
                                zreVar.setIcon(mlbVar.send_plain ? R.drawable.permission_locked : 0);
                            }
                        }
                        i2 = 2;
                        if (i3 == i2) {
                        }
                        break;
                    case 5:
                        uba ubaVar = (uba) view;
                        if (i3 != 2 || (i != hd2Var.s0 && i != hd2Var.A0)) {
                            ubaVar.setAlpha(1.0f);
                            break;
                        } else {
                            ubaVar.setAlpha(hd2Var.N);
                            break;
                        }
                        break;
                    case 6:
                        gse gseVar = (gse) view;
                        if (i == hd2Var.Q0) {
                            int i12 = hd2Var.S.until_date;
                            gseVar.c(md6.M0(2131743065, null), (i12 == 0 || Math.abs(((long) i12) - (System.currentTimeMillis() / 1000)) > 315360000) ? md6.M0(2131743035, null) : md6.v(hd2Var.S.until_date), false);
                            break;
                        }
                        break;
                    case 7:
                        jk8 jk8Var = (jk8) view;
                        String M0 = (hif.D(w8dVar) && hd2Var.x.creator) ? md6.M0(2131752356, null) : md6.M0(2131752457, null);
                        this.e = true;
                        jk8Var.getTextView().setEnabled(hd2Var.M || hd2Var.x.creator);
                        jk8Var.getTextView().setSingleLine(true);
                        jk8Var.getTextView().setImeOptions(6);
                        jk8Var.o(hd2Var.W, M0, false);
                        this.e = false;
                        break;
                    case 10:
                        gg2 gg2Var = (gg2) view;
                        boolean z9 = gg2Var.getTag() != null && ((Integer) gg2Var.getTag()).intValue() == i;
                        gg2Var.setTag(Integer.valueOf(i));
                        if (i != hd2Var.L0) {
                            if (i != hd2Var.N0) {
                                if (i != hd2Var.M0) {
                                    if (i != hd2Var.F0) {
                                        if (i != hd2Var.G0) {
                                            if (i != hd2Var.n0) {
                                                if (i != hd2Var.H0) {
                                                    if (i != hd2Var.I0) {
                                                        if (i != hd2Var.J0) {
                                                            if (i != hd2Var.K0) {
                                                                if (i != hd2Var.T0) {
                                                                    if (i != hd2Var.U0) {
                                                                        if (i != hd2Var.V0) {
                                                                            if (i != hd2Var.Y0) {
                                                                                if (i != hd2Var.Z0) {
                                                                                    if (i == hd2Var.a1) {
                                                                                        gg2Var.e(md6.M0(2131751243, null), "", klbVar2.delete_stories, true, z9);
                                                                                        break;
                                                                                    }
                                                                                } else {
                                                                                    gg2Var.e(md6.M0(2131751241, null), "", klbVar2.edit_stories, true, z9);
                                                                                    break;
                                                                                }
                                                                            } else {
                                                                                gg2Var.e(md6.M0(2131751234, null), "", klbVar2.post_stories, true, z9);
                                                                                break;
                                                                            }
                                                                        } else {
                                                                            gg2Var.e(md6.M0(2131751244, null), "", klbVar2.delete_messages, true, z9);
                                                                            break;
                                                                        }
                                                                    } else {
                                                                        gg2Var.e(md6.M0(2131751242, null), "", klbVar2.edit_messages, true, z9);
                                                                        break;
                                                                    }
                                                                } else {
                                                                    gg2Var.e(md6.M0(2131751235, null), "", klbVar2.post_messages, true, z9);
                                                                    break;
                                                                }
                                                            } else {
                                                                gg2Var.e(md6.M0(2131745129, null), "", (hd2Var.S.send_roundvideos || mlbVar.send_roundvideos) ? false : true, true, z9);
                                                                gg2Var.setIcon(mlbVar.send_roundvideos ? R.drawable.permission_locked : 0);
                                                                break;
                                                            }
                                                        } else {
                                                            gg2Var.e(md6.M0(2131745126, null), "", (hd2Var.S.send_voices || mlbVar.send_voices) ? false : true, true, z9);
                                                            gg2Var.setIcon(mlbVar.send_voices ? R.drawable.permission_locked : 0);
                                                            break;
                                                        }
                                                    } else {
                                                        gg2Var.e(md6.M0(2131745132, null), "", (hd2Var.S.send_docs || mlbVar.send_docs) ? false : true, true, z9);
                                                        gg2Var.setIcon(mlbVar.send_docs ? R.drawable.permission_locked : 0);
                                                        break;
                                                    }
                                                } else {
                                                    gg2Var.e(md6.M0(2131745131, null), "", (hd2Var.S.send_audios || mlbVar.send_audios) ? false : true, true, z9);
                                                    gg2Var.setIcon(mlbVar.send_audios ? R.drawable.permission_locked : 0);
                                                    break;
                                                }
                                            } else {
                                                gg2Var.e(md6.M0(2131743038, null), "", (hd2Var.S.send_reactions || mlbVar.send_reactions) ? false : true, true, false);
                                                gg2Var.setIcon(mlbVar.send_reactions ? R.drawable.permission_locked : 0);
                                                break;
                                            }
                                        } else {
                                            gg2Var.e(md6.M0(2131745127, null), "", (hd2Var.S.send_videos || mlbVar.send_videos) ? false : true, true, z9);
                                            gg2Var.setIcon(mlbVar.send_videos ? R.drawable.permission_locked : 0);
                                            break;
                                        }
                                    } else {
                                        gg2Var.e(md6.M0(2131745130, null), "", (hd2Var.S.send_photos || mlbVar.send_photos) ? false : true, true, z9);
                                        gg2Var.setIcon(mlbVar.send_photos ? R.drawable.permission_locked : 0);
                                        break;
                                    }
                                } else {
                                    gg2Var.e(md6.M0(2131745125, null), "", (hd2Var.S.send_polls || mlbVar.send_polls) ? false : true, true, z9);
                                    gg2Var.setIcon(mlbVar.send_polls ? R.drawable.permission_locked : 0);
                                    break;
                                }
                            } else {
                                String M02 = md6.M0(2131743063, null);
                                mlb mlbVar3 = hd2Var.S;
                                gg2Var.e(M02, "", (mlbVar3.embed_links || mlbVar.embed_links || mlbVar3.send_plain || mlbVar.send_plain) ? false : true, true, z9);
                                gg2Var.setIcon(mlbVar.embed_links ? R.drawable.permission_locked : 0);
                                break;
                            }
                        } else {
                            gg2Var.e(md6.M0(2131745128, null), "", (hd2Var.S.send_stickers || mlbVar.send_stickers) ? false : true, true, z9);
                            gg2Var.setIcon(mlbVar.send_stickers ? R.drawable.permission_locked : 0);
                            break;
                        }
                        break;
                    case 11:
                        ((xqe) view).a(hd2Var.w, hd2Var.W, i3 == 0, false, new fe2(this, (byte) 22));
                        break;
                }
            case 1:
                E(z89Var, i);
                break;
            case 2:
                F(z89Var, i);
                break;
            default:
                re9 re9Var = (re9) obj;
                int i13 = z89Var.f;
                View view2 = z89Var.a;
                if (i13 == 0) {
                    bse bseVar = (bse) view2;
                    if (this.e) {
                        if (i >= 0 && i < re9Var.f.size()) {
                            ybfVar = (ybf) re9Var.f.get(i);
                        }
                        break;
                    } else {
                        int i14 = re9Var.e;
                        int i15 = (i14 < 0 || i <= i14) ? i : i - 1;
                        if (i15 >= 0 && i15 < re9Var.h.size()) {
                            ybfVar = (ybf) re9Var.h.get(i15);
                            break;
                        }
                        z2 = false;
                    }
                    if (ybfVar != null) {
                        String str = ybfVar.c;
                        if (str == null) {
                            str = ybfVar.b;
                        }
                        bseVar.b(str, ybfVar.b, false, !z2);
                        bseVar.setChecked(re9Var.r.contains(ybfVar.a));
                        break;
                    }
                } else if (i13 == 1) {
                    break;
                }
                break;
        }
    }

    @Override // d89
    public final z89 x(ViewGroup viewGroup, int i) {
        View view;
        View view2;
        int i2;
        ave aveVar;
        View view3;
        int i3;
        ave aveVar2;
        View view4;
        ave aveVar3;
        ave aveVar4;
        ave aveVar5;
        int i4;
        ave aveVar6;
        View view5;
        byte b = this.c;
        byte b2 = 20;
        Object obj = this.f;
        byte b3 = 16;
        Context context = this.d;
        byte b4 = 1;
        switch (b) {
            case 0:
                hd2 hd2Var = (hd2) obj;
                switch (i) {
                    case 0:
                        View uhfVar = new uhf(context, null);
                        fwe.h(eve.X5, null, uhfVar);
                        view = uhfVar;
                        break;
                    case 1:
                        view = new mse(context);
                        break;
                    case 2:
                    default:
                        View tteVar = new tte(context);
                        fwe.h(eve.X5, null, tteVar);
                        view = tteVar;
                        break;
                    case 3:
                        View bh5Var = new bh5(this.d, eve.F6, 21, 15, true, null);
                        fwe.h(eve.X5, null, bh5Var);
                        view2 = bh5Var;
                        view = view2;
                        break;
                    case 4:
                    case 9:
                        View zreVar = new zre(context);
                        fwe.h(eve.X5, null, zreVar);
                        view = zreVar;
                        break;
                    case 5:
                        view = new uba(context, (s98) null);
                        break;
                    case 6:
                        View gseVar = new gse(null, context, false);
                        fwe.h(eve.X5, null, gseVar);
                        view = gseVar;
                        break;
                    case 7:
                        jk8 jk8Var = new jk8(context, 0, null, null);
                        fwe.h(eve.X5, null, jk8Var);
                        jk8Var.d(new u(this, b3));
                        view = jk8Var;
                        break;
                    case 8:
                        FrameLayout frameLayout = new FrameLayout(context);
                        hd2Var.d = frameLayout;
                        int i5 = eve.U6;
                        fwe.h(i5, null, frameLayout);
                        hd2Var.e = new FrameLayout(context);
                        xo xoVar = new xo(context, true, false, false);
                        hd2Var.f = xoVar;
                        xoVar.setTypeface(pm.o());
                        hd2Var.f.setTextColor(-1);
                        hd2Var.f.setTextSize(pm.M(14.0f));
                        hd2Var.f.setGravity(17);
                        xo xoVar2 = hd2Var.f;
                        StringBuilder sb = new StringBuilder(md6.M0(2131754452, null));
                        sb.append(" ");
                        sb.append(md6.M0(hd2Var.O ? 2131754451 : 2131754450, null));
                        xoVar2.setText(sb.toString());
                        hd2Var.e.addView(hd2Var.f, f2i.e(-2, -2, 17));
                        hd2Var.e.setBackground(wue.f(eve.xi, 4.0f));
                        hd2Var.e.setOnClickListener(new x71(this, b3));
                        hd2Var.d.addView(hd2Var.e, f2i.d(-1, 48.0f, jq7.D1, 14.0f, 28.0f, 14.0f, 14.0f));
                        hd2Var.d.setLayoutParams(new l89(-1, -2));
                        View view6 = new View(context);
                        fwe.h(i5, null, view6);
                        hd2Var.d.setClipChildren(false);
                        hd2Var.d.setClipToPadding(false);
                        hd2Var.d.addView(view6, f2i.d(-1, 800.0f, 87, 0.0f, 0.0f, 0.0f, -800.0f));
                        view = hd2Var.d;
                        break;
                    case 10:
                        gg2 gg2Var = new gg2(4, 21, hd2Var.getResourceProvider(), this.d, false);
                        gg2Var.setPad(1);
                        gg2Var.getCheckBoxRound().setDrawBackgroundAsArc(14);
                        gg2Var.getCheckBoxRound().b(eve.P6, eve.a7, eve.e7);
                        gg2Var.setEnabled(true);
                        fwe.h(eve.X5, null, gg2Var);
                        view = gg2Var;
                        break;
                    case 11:
                        i2 = ((e) hd2Var).currentAccount;
                        long j = -hd2Var.s;
                        aveVar = ((e) hd2Var).resourceProvider;
                        view2 = new xqe(i2, j, aveVar, this.d);
                        view = view2;
                        break;
                }
                return new k79(view);
            case 1:
                if (i != 0) {
                    switch (i) {
                        case 2:
                            view3 = new ase(context);
                            break;
                        case 3:
                            view3 = new bh5(context);
                            break;
                        case 4:
                        case 5:
                            view3 = new tte(context);
                            break;
                        case 6:
                            view3 = new mse(context);
                            break;
                        case 7:
                            wre wreVar = new wre(context);
                            wreVar.g(eve.D5, eve.A6);
                            wreVar.s = 64;
                            wreVar.x = (byte) 60;
                            wreVar.y = 20;
                            view3 = wreVar;
                            break;
                        default:
                            view3 = new uba(context, (s98) null);
                            break;
                    }
                } else {
                    zse zseVar = new zse(context);
                    zseVar.e = 50;
                    zseVar.n = (byte) 21;
                    TextView textView = new TextView(context);
                    zseVar.a = textView;
                    fwe.X(textView, eve.A6, null);
                    qm8.x(textView, 1, 16.0f, 1, 1);
                    textView.setSingleLine(true);
                    textView.setGravity((md6.a0 ? 5 : 3) | 16);
                    TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
                    textView.setEllipsize(truncateAt);
                    boolean z = md6.a0;
                    zseVar.addView(textView, f2i.d(-1, -1.0f, (z ? 5 : 3) | 48, z ? 21.0f : 64.0f, 0.0f, z ? 64.0f : 21.0f, 0.0f));
                    TextView textView2 = new TextView(context);
                    zseVar.b = textView2;
                    fwe.X(textView2, eve.t6, null);
                    textView2.setTextSize(1, 13.0f);
                    textView2.setGravity(md6.a0 ? 5 : 3);
                    textView2.setLines(1);
                    textView2.setMaxLines(1);
                    textView2.setSingleLine(true);
                    textView2.setPadding(0, 0, 0, 0);
                    textView2.setEllipsize(truncateAt);
                    boolean z2 = md6.a0;
                    zseVar.addView(textView2, f2i.d(-2, -2.0f, (z2 ? 5 : 3) | 48, z2 ? 21.0f : 64.0f, 36.0f, z2 ? 64.0f : 21.0f, 0.0f));
                    RadioButton radioButton = new RadioButton(context);
                    zseVar.c = radioButton;
                    radioButton.setSize(pm.M(20.0f));
                    fwe.O(radioButton, eve.a7, eve.b7, null);
                    zseVar.addView(radioButton, f2i.d(20, 20.0f, (md6.a0 ? 5 : 3) | 16, 22.0f, 0.0f, 22.0f, 0.0f));
                    zseVar.h = md6.a0;
                    zseVar.setClipChildren(false);
                    view3 = zseVar;
                }
                return new k79(view3);
            case 2:
                v68 v68Var = (v68) obj;
                d78 d78Var = v68Var.t0;
                switch (i) {
                    case 1:
                        Context context2 = v68Var.getContext();
                        boolean z3 = this.e;
                        i3 = ((e) d78Var).currentAccount;
                        aveVar2 = ((e) d78Var).resourceProvider;
                        y68 y68Var = new y68(z3 ? 1 : 0, i3, aveVar2, context2);
                        v68Var.f = y68Var;
                        fwe.h(eve.X5, d78Var.getResourceProvider(), y68Var);
                        y68Var.a(v68Var.h, false);
                        y68Var.setOnColorClick(new q68(this, b4));
                        view4 = y68Var;
                        break;
                    case 2:
                    default:
                        view4 = new mse(v68Var.getContext(), d78Var.getResourceProvider());
                        break;
                    case 3:
                        u68 u68Var = new u68(v68Var, v68Var.getContext());
                        v68Var.H = u68Var;
                        u68Var.b(false);
                        view4 = u68Var;
                        break;
                    case 4:
                        View m62Var = new m62(v68Var.getContext(), (byte) 19);
                        m62Var.setTag(-33024);
                        view4 = m62Var;
                        break;
                    case 5:
                        View view7 = new View(v68Var.getContext());
                        view7.setTag(-33024);
                        view4 = view7;
                        break;
                    case 6:
                        View wreVar2 = new wre(v68Var.getContext(), d78Var.getResourceProvider());
                        fwe.h(eve.X5, d78Var.getResourceProvider(), wreVar2);
                        view4 = wreVar2;
                        break;
                    case 7:
                        Context context3 = v68Var.getContext();
                        aveVar3 = ((e) d78Var).resourceProvider;
                        View bh5Var2 = new bh5(context3, aveVar3);
                        fwe.h(eve.X5, d78Var.getResourceProvider(), bh5Var2);
                        view4 = bh5Var2;
                        break;
                    case 8:
                        Context context4 = v68Var.getContext();
                        aveVar4 = ((e) d78Var).resourceProvider;
                        View n68Var = new n68(aveVar4, context4, false);
                        n68Var.setTag(-33024);
                        view4 = n68Var;
                        break;
                    case 9:
                        aveVar5 = ((e) d78Var).resourceProvider;
                        fl4 fl4Var = new fl4(context, aveVar5);
                        fl4Var.setIsSingleCell(true);
                        fl4Var.setViewType(35);
                        fl4Var.setTag(-33024);
                        view4 = fl4Var;
                        break;
                    case 10:
                        View m62Var2 = new m62(v68Var.getContext(), b2);
                        m62Var2.setTag(-33024);
                        view4 = m62Var2;
                        break;
                    case 11:
                        view4 = new t68(v68Var, v68Var.getContext());
                        break;
                    case 12:
                        Context context5 = v68Var.getContext();
                        i4 = ((e) d78Var).currentAccount;
                        aveVar6 = ((e) d78Var).resourceProvider;
                        View b05Var = new b05(i4, aveVar6, context5);
                        b05Var.setTag(-33024);
                        view4 = b05Var;
                        break;
                }
                return new k79(view4);
            default:
                if (i == 0) {
                    view5 = new bse(context);
                } else if (i != 2) {
                    view5 = new uba(context, (s98) null);
                } else {
                    bh5 bh5Var3 = new bh5(context);
                    bh5Var3.setText(md6.M0(2131752047, null));
                    view5 = bh5Var3;
                }
                return new k79(view5);
        }
    }

    @Override // d89
    public final void y(z89 z89Var) {
        dmc dmcVar;
        dmc dmcVar2;
        byte b = this.c;
        Object obj = this.f;
        switch (b) {
            case 0:
                hd2 hd2Var = (hd2) obj;
                if (z89Var.b() == hd2Var.y0) {
                    hd2Var.z0(z89Var.a);
                    break;
                }
                break;
            case 1:
                View view = z89Var.a;
                if (view instanceof zse) {
                    ((zse) view).c();
                    break;
                }
                break;
            case 2:
                v68 v68Var = (v68) obj;
                ArrayList arrayList = v68Var.p0;
                int i = z89Var.f;
                View view2 = z89Var.a;
                if (i != 10) {
                    boolean z = true;
                    if (i != 8) {
                        if (i == 12) {
                            b05 b05Var = (b05) view2;
                            int b2 = z89Var.b() - v68Var.f0;
                            if (v68Var.N != null && b2 >= 0 && b2 < arrayList.size()) {
                                kxc kxcVar = (kxc) arrayList.get(b2);
                                b05Var.h(kxcVar, false, false, false, true, false);
                                ztb ztbVar = v68Var.r;
                                if ((ztbVar == null || ztbVar.collectible_id != kxcVar.id) && ((dmcVar = v68Var.s) == null || dmcVar.collectible_id != kxcVar.id)) {
                                    z = false;
                                }
                                b05Var.f(z, false);
                                break;
                            }
                        }
                    } else {
                        n68 n68Var = (n68) view2;
                        int b3 = z89Var.b() - v68Var.f0;
                        if (b3 >= 0 && b3 < arrayList.size()) {
                            kxc kxcVar2 = (kxc) arrayList.get(b3);
                            n68Var.a(b3, kxcVar2);
                            ztb ztbVar2 = v68Var.r;
                            if ((ztbVar2 == null || ztbVar2.collectible_id != kxcVar2.id) && ((dmcVar2 = v68Var.s) == null || dmcVar2.collectible_id != kxcVar2.id)) {
                                z = false;
                            }
                            n68Var.b(z, false);
                            break;
                        }
                    }
                } else {
                    v68Var.J = view2;
                    view2.post(new p68(v68Var, (byte) 2));
                    break;
                }
                break;
        }
    }

    @Override // d89
    public final void z(z89 z89Var) {
        switch (this.c) {
            case 0:
                int b = z89Var.b();
                hd2 hd2Var = (hd2) this.f;
                if (b == hd2Var.z0 && hd2Var.getParentActivity() != null) {
                    pm.x1(hd2Var.getParentActivity().getCurrentFocus());
                    break;
                }
                break;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public gd2(v68 v68Var, Context context, int i) {
        this.c = (byte) 2;
        this.f = v68Var;
        this.d = context;
        this.e = i;
    }

    public /* synthetic */ gd2(e eVar, Context context, boolean z, byte b) {
        this.c = b;
        this.f = eVar;
        this.d = context;
        this.e = z;
    }
}
