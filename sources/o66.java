// default package

import android.content.Context;
import android.graphics.Point;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import org.telegram.messenger.beta.R;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.RadioButton;
import org.telegram.ui.Dictation.DictationAsr;
import org.telegram.ui.LanguageSelectActivity;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class o66 extends bh9 {
    public final /* synthetic */ byte c;
    public final Context d;
    public final boolean e;
    public final /* synthetic */ e f;

    public /* synthetic */ o66(e eVar, Context context, boolean z, byte b) {
        this.c = b;
        this.f = eVar;
        this.d = context;
        this.e = z;
    }

    @Override // bh9
    public final boolean D(ci9 ci9Var) {
        switch (this.c) {
            case 0:
                int i = ci9Var.f;
                if (i == 0 || i == 4 || i == 5 || i == 2 || i == 7) {
                    break;
                }
                break;
            default:
                if (ci9Var.f == 0) {
                    break;
                }
                break;
        }
        return true;
    }

    /* JADX WARN: Code restructure failed: missing block: B:29:0x004c, code lost:
    
        if (r2.q0() != false) goto L26;
     */
    /* JADX WARN: Type inference failed for: r4v2, types: [boolean, int] */
    @Override // gh9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int b() {
        int i;
        byte b = this.c;
        e eVar = this.f;
        boolean z = this.e;
        switch (b) {
            case 0:
                LanguageSelectActivity languageSelectActivity = (LanguageSelectActivity) eVar;
                if (z) {
                    ArrayList arrayList = languageSelectActivity.e;
                    if (arrayList != null) {
                        return arrayList.size();
                    }
                    return 0;
                }
                languageSelectActivity.s0();
                ?? Z = DictationAsr.Z();
                int i2 = Z;
                if (languageSelectActivity.q0()) {
                    i2 = Z + 1;
                }
                if (!DictationAsr.Z()) {
                    i = i2;
                    break;
                }
                i = i2 + 1;
                int size = languageSelectActivity.f.size() + i + 1;
                return !languageSelectActivity.h.isEmpty() ? size + languageSelectActivity.h.size() + 1 : size;
            default:
                zn9 zn9Var = (zn9) eVar;
                if (!z) {
                    return zn9Var.h.size() + (zn9Var.e < 0 ? 0 : 1);
                }
                ArrayList arrayList2 = zn9Var.f;
                if (arrayList2 != null) {
                    return arrayList2.size();
                }
                return 0;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:17:0x0025, code lost:
    
        if (r6 == 0) goto L22;
     */
    @Override // gh9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int d(int i) {
        int i2;
        byte b = this.c;
        e eVar = this.f;
        boolean z = this.e;
        switch (b) {
            case 0:
                LanguageSelectActivity languageSelectActivity = (LanguageSelectActivity) eVar;
                if (!z) {
                    languageSelectActivity.s0();
                    if (languageSelectActivity.n >= 0) {
                        i2 = i - 1;
                        break;
                    } else {
                        i2 = i;
                    }
                    if (languageSelectActivity.r >= 0) {
                        int i3 = i2 - 1;
                        if (i2 != 0) {
                            i2 = i3;
                        }
                    }
                    if (DictationAsr.Z() || languageSelectActivity.q0()) {
                        int i4 = i2 - 1;
                        if (i2 != 0) {
                            i2 = i4;
                        }
                    }
                    int i5 = i2 - 1;
                    if (i2 != 0) {
                        if (!languageSelectActivity.h.isEmpty()) {
                            if (i5 != languageSelectActivity.h.size()) {
                                if (i5 == languageSelectActivity.f.size() + languageSelectActivity.h.size() + 1) {
                                }
                            }
                        }
                        if (!languageSelectActivity.h.isEmpty() || i5 != languageSelectActivity.f.size()) {
                            languageSelectActivity.s = i - i5;
                        }
                    }
                }
                break;
            default:
                if (z || i != ((zn9) eVar).e) {
                    break;
                }
                break;
        }
        return 0;
    }

    /* JADX WARN: Code restructure failed: missing block: B:164:0x030d, code lost:
    
        if (r2 == (r0.e.size() - 1)) goto L163;
     */
    /* JADX WARN: Code restructure failed: missing block: B:165:0x0361, code lost:
    
        r0 = false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:176:0x035f, code lost:
    
        r0 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x003d, code lost:
    
        if (r2 == (r0.f.size() - 1)) goto L26;
     */
    /* JADX WARN: Code restructure failed: missing block: B:184:0x0331, code lost:
    
        if (r2 == (r0.h.size() - 1)) goto L163;
     */
    /* JADX WARN: Code restructure failed: missing block: B:193:0x035d, code lost:
    
        if (r2 == (r0.f.size() - 1)) goto L163;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x0064, code lost:
    
        r2 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x0062, code lost:
    
        if (r2 == (r0.h.size() - 1)) goto L26;
     */
    /* JADX WARN: Code restructure failed: missing block: B:96:0x01b7, code lost:
    
        if (r4 <= java.lang.Math.min((r8.x - nm.M(34.0f)) / 2.0f, (r8.x - nm.M(84.0f)) - r1.getTextView().getPaint().measureText(r2))) goto L80;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:72:0x01bc  */
    @Override // gh9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void t(ci9 ci9Var, int i) {
        cj6 cj6Var;
        boolean z;
        int i2;
        int i3;
        String sb;
        boolean z2;
        int i4 = i;
        byte b = this.c;
        boolean z3 = this.e;
        CharSequence charSequence = null;
        r5 = null;
        r5 = null;
        r5 = null;
        p3f p3fVar = null;
        charSequence = null;
        e eVar = this.f;
        switch (b) {
            case 0:
                LanguageSelectActivity languageSelectActivity = (LanguageSelectActivity) eVar;
                int i5 = ci9Var.f;
                View view = ci9Var.a;
                if (i5 == 0) {
                    if (!z3) {
                        i4 -= languageSelectActivity.s;
                    }
                    sje sjeVar = (sje) view;
                    sjeVar.c();
                    if (!z3) {
                        if (!languageSelectActivity.h.isEmpty() && i4 >= 0 && i4 < languageSelectActivity.h.size()) {
                            cj6Var = (cj6) languageSelectActivity.h.get(i4);
                            break;
                        } else {
                            if (!languageSelectActivity.h.isEmpty()) {
                                i4 = eu2.l(1, i4, languageSelectActivity.h);
                            }
                            cj6Var = (i4 < 0 || i4 >= languageSelectActivity.f.size()) ? null : (cj6) languageSelectActivity.f.get(i4);
                            break;
                        }
                    } else {
                        cj6Var = (i4 < 0 || i4 >= languageSelectActivity.e.size()) ? null : (cj6) languageSelectActivity.e.get(i4);
                        break;
                    }
                    if (cj6Var != null) {
                        boolean h = cj6Var.h();
                        String str = cj6Var.a;
                        if (h) {
                            sjeVar.b(String.format("%1$s (%2$s)", str, fj6.M0(2131748693, null)), cj6Var.b, !z);
                        } else {
                            sjeVar.b(str, cj6Var.b, !z);
                        }
                    }
                    sjeVar.setChecked(cj6Var == fj6.D0().B);
                    break;
                } else {
                    switch (i5) {
                        case 2:
                            tie tieVar = (tie) view;
                            View view2 = tieVar.e;
                            TextView textView = tieVar.d;
                            TextView textView2 = tieVar.c;
                            boolean z4 = tieVar.L;
                            boolean z5 = fj6.a0;
                            if (z4 != z5) {
                                tieVar.L = z5;
                                textView2.setGravity((z5 ? 5 : 3) | 16);
                                tieVar.removeView(textView2);
                                boolean z6 = fj6.a0;
                                tieVar.addView(textView2, euh.d(-1, -1.0f, (z6 ? 5 : 3) | 48, z6 ? 70.0f : tieVar.I, 0.0f, z6 ? tieVar.I : 70.0f, 0.0f));
                                textView.setGravity(fj6.a0 ? 5 : 3);
                                tieVar.removeView(textView);
                                boolean z7 = fj6.a0;
                                tieVar.addView(textView, euh.d(-2, -2.0f, (z7 ? 5 : 3) | 48, z7 ? 64.0f : tieVar.I, 36.0f, z7 ? tieVar.I : 64.0f, 0.0f));
                                tieVar.removeView(view2);
                                tieVar.addView(view2, euh.d(37, 20.0f, (fj6.a0 ? 3 : 5) | 16, 22.0f, 0.0f, 22.0f, 0.0f));
                            }
                            i2 = languageSelectActivity.manualTranslationPosition;
                            if (i4 != i2) {
                                i3 = languageSelectActivity.autoTranslationPosition;
                                if (i4 == i3) {
                                    CharSequence M0 = fj6.M0(2131744849, null);
                                    boolean y = languageSelectActivity.getMessagesController().o4.y();
                                    if (!languageSelectActivity.getMessagesController().o4.w() && !languageSelectActivity.getMessagesController().o4.y()) {
                                        r6 = false;
                                    }
                                    tieVar.f(M0, y, r6);
                                    tieVar.setCheckBoxIcon(languageSelectActivity.getUserConfig().p() ? 0 : R.drawable.permission_locked);
                                    break;
                                }
                            } else {
                                tieVar.f(fj6.M0(2131744850, null), languageSelectActivity.getMessagesController().o4.w(), true);
                                tieVar.setCheckBoxIcon(0);
                                break;
                            }
                            break;
                        case 3:
                            ((bm5) view).setText(fj6.M0(2131748696, null));
                            break;
                        case 4:
                            nke nkeVar = (nke) view;
                            nkeVar.d();
                            HashSet k0 = zn9.k0();
                            String M02 = fj6.M0(2131751281, null);
                            try {
                                boolean[] zArr = new boolean[1];
                                if (k0.size() != 0) {
                                    if (k0.size() != 1) {
                                        Iterator it = k0.iterator();
                                        StringBuilder sb2 = new StringBuilder();
                                        Object[] objArr = true;
                                        while (it.hasNext()) {
                                            String str2 = (String) it.next();
                                            if (objArr == false) {
                                                sb2.append(", ");
                                            }
                                            String B0 = h2f.B0(h2f.H0(str2, zArr, null));
                                            if (B0 != null) {
                                                sb2.append(B0);
                                                objArr = false;
                                            }
                                        }
                                        sb = sb2.toString();
                                        try {
                                            float measureText = nkeVar.getValueTextView().getPaint().measureText(sb);
                                            Point point = nm.q;
                                            break;
                                        } catch (Exception unused) {
                                            break;
                                        }
                                    } else {
                                        charSequence = h2f.B0(h2f.H0((String) k0.iterator().next(), zArr, null));
                                    }
                                } else {
                                    charSequence = "";
                                }
                            } catch (Exception unused2) {
                            }
                            if (charSequence == null) {
                                charSequence = String.format(fj6.J0(k0.size(), "Languages"), Integer.valueOf(k0.size()));
                            }
                            nkeVar.c(M02, charSequence, true, false);
                            break;
                        case 5:
                            ((nke) view).d();
                            break;
                        case 6:
                            fje fjeVar = (fje) view;
                            lg1 lg1Var = fjeVar.a;
                            boolean z8 = fjeVar.n;
                            boolean z9 = fj6.a0;
                            if (z8 != z9) {
                                fjeVar.n = z9;
                                lg1Var.setGravity(z9 ? 5 : 3);
                                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) lg1Var.getLayoutParams();
                                layoutParams.gravity = (fj6.a0 ? 5 : 3) | 48;
                                lg1Var.setLayoutParams(layoutParams);
                            }
                            if (i4 != 0) {
                                fjeVar.setTopPadding(0);
                                fjeVar.setBottomPadding(16);
                                break;
                            } else {
                                fjeVar.setText(fj6.M0(2131743369, null));
                                fjeVar.setTopPadding(11);
                                fjeVar.setBottomPadding(16);
                                break;
                            }
                        case 7:
                            pie pieVar = (pie) view;
                            if (i4 != languageSelectActivity.n) {
                                pieVar.o(R.drawable.outline_ai_translate2, fj6.M0(2131748686, null), false);
                                pieVar.setSubtitle(fj6.M0(2131748685, null));
                                break;
                            } else {
                                pieVar.o(R.drawable.msg2_speech, fj6.M0(2131748679, null), languageSelectActivity.r >= 0);
                                pieVar.setSubtitle(fj6.M0(2131744750, null));
                                break;
                            }
                    }
                }
                break;
            default:
                zn9 zn9Var = (zn9) eVar;
                int i6 = ci9Var.f;
                View view3 = ci9Var.a;
                if (i6 == 0) {
                    uie uieVar = (uie) view3;
                    if (z3) {
                        if (i4 >= 0 && i4 < zn9Var.f.size()) {
                            p3fVar = (p3f) zn9Var.f.get(i4);
                        }
                        break;
                    } else {
                        int i7 = zn9Var.e;
                        if (i7 >= 0 && i4 > i7) {
                            i4--;
                        }
                        if (i4 >= 0 && i4 < zn9Var.h.size()) {
                            p3fVar = (p3f) zn9Var.h.get(i4);
                            break;
                        }
                        z2 = false;
                    }
                    if (p3fVar != null) {
                        String str3 = p3fVar.c;
                        if (str3 == null) {
                            str3 = p3fVar.b;
                        }
                        uieVar.b(str3, p3fVar.b, false, !z2);
                        uieVar.setChecked(zn9Var.r.contains(p3fVar.a));
                        break;
                    }
                } else if (i6 == 1) {
                    break;
                }
                break;
        }
        return;
        charSequence = sb;
        if (charSequence == null) {
        }
        nkeVar.c(M02, charSequence, true, false);
    }

    @Override // gh9
    public final ci9 x(ViewGroup viewGroup, int i) {
        View view;
        View view2;
        byte b = this.c;
        Context context = this.d;
        switch (b) {
            case 0:
                if (i != 0) {
                    switch (i) {
                        case 2:
                            view = new tie(context);
                            break;
                        case 3:
                            view = new bm5(context);
                            break;
                        case 4:
                        case 5:
                            view = new nke(context);
                            break;
                        case 6:
                            view = new fje(context);
                            break;
                        case 7:
                            pie pieVar = new pie(context);
                            pieVar.g(yle.D5, yle.A6);
                            pieVar.s = 64;
                            pieVar.x = (byte) 60;
                            pieVar.y = 20;
                            view = pieVar;
                            break;
                        default:
                            view = new tma(context, (y69) null);
                            break;
                    }
                } else {
                    sje sjeVar = new sje(context);
                    sjeVar.e = 50;
                    sjeVar.n = (byte) 21;
                    TextView textView = new TextView(context);
                    sjeVar.a = textView;
                    ane.X(textView, yle.A6, null);
                    nu8.x(textView, 1, 16.0f, 1, 1);
                    textView.setSingleLine(true);
                    textView.setGravity((fj6.a0 ? 5 : 3) | 16);
                    TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
                    textView.setEllipsize(truncateAt);
                    boolean z = fj6.a0;
                    sjeVar.addView(textView, euh.d(-1, -1.0f, (z ? 5 : 3) | 48, z ? 21.0f : 64.0f, 0.0f, z ? 64.0f : 21.0f, 0.0f));
                    TextView textView2 = new TextView(context);
                    sjeVar.b = textView2;
                    ane.X(textView2, yle.t6, null);
                    textView2.setTextSize(1, 13.0f);
                    textView2.setGravity(fj6.a0 ? 5 : 3);
                    textView2.setLines(1);
                    textView2.setMaxLines(1);
                    textView2.setSingleLine(true);
                    textView2.setPadding(0, 0, 0, 0);
                    textView2.setEllipsize(truncateAt);
                    boolean z2 = fj6.a0;
                    sjeVar.addView(textView2, euh.d(-2, -2.0f, (z2 ? 5 : 3) | 48, z2 ? 21.0f : 64.0f, 36.0f, z2 ? 64.0f : 21.0f, 0.0f));
                    RadioButton radioButton = new RadioButton(context);
                    sjeVar.c = radioButton;
                    radioButton.setSize(nm.M(20.0f));
                    ane.O(radioButton, yle.a7, yle.b7, null);
                    sjeVar.addView(radioButton, euh.d(20, 20.0f, (fj6.a0 ? 5 : 3) | 16, 22.0f, 0.0f, 22.0f, 0.0f));
                    sjeVar.h = fj6.a0;
                    sjeVar.setClipChildren(false);
                    view = sjeVar;
                }
                return new mg9(view);
            default:
                if (i == 0) {
                    view2 = new uie(context);
                } else if (i != 2) {
                    view2 = new tma(context, (y69) null);
                } else {
                    bm5 bm5Var = new bm5(context);
                    bm5Var.setText(fj6.M0(2131752047, null));
                    view2 = bm5Var;
                }
                return new mg9(view2);
        }
    }

    @Override // gh9
    public final void y(ci9 ci9Var) {
        switch (this.c) {
            case 0:
                View view = ci9Var.a;
                if (view instanceof sje) {
                    ((sje) view).c();
                    break;
                }
                break;
        }
    }
}
