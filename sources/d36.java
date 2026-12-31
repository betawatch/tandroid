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

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class d36 extends qb9 {
    public final /* synthetic */ byte c;
    public final Context d;
    public final boolean e;
    public final /* synthetic */ e f;

    public /* synthetic */ d36(e eVar, Context context, boolean z, byte b) {
        this.c = b;
        this.f = eVar;
        this.d = context;
        this.e = z;
    }

    @Override // qb9
    public final boolean D(rc9 rc9Var) {
        switch (this.c) {
            case 0:
                int i = rc9Var.f;
                if (i == 0 || i == 4 || i == 5 || i == 2 || i == 7) {
                    break;
                }
                break;
            default:
                if (rc9Var.f == 0) {
                    break;
                }
                break;
        }
        return true;
    }

    /* JADX WARN: Code restructure failed: missing block: B:29:0x004c, code lost:
    
        if (r2.p0() != false) goto L26;
     */
    /* JADX WARN: Type inference failed for: r4v2, types: [boolean, int] */
    @Override // vb9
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
                languageSelectActivity.r0();
                ?? Z = DictationAsr.Z();
                int i2 = Z;
                if (languageSelectActivity.p0()) {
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
                mi9 mi9Var = (mi9) eVar;
                if (!z) {
                    return mi9Var.h.size() + (mi9Var.e < 0 ? 0 : 1);
                }
                ArrayList arrayList2 = mi9Var.f;
                if (arrayList2 != null) {
                    return arrayList2.size();
                }
                return 0;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:17:0x0025, code lost:
    
        if (r6 == 0) goto L22;
     */
    @Override // vb9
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
                    languageSelectActivity.r0();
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
                    if (DictationAsr.Z() || languageSelectActivity.p0()) {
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
                if (z || i != ((mi9) eVar).e) {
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
    
        if (r4 <= java.lang.Math.min((r8.x - pm.M(34.0f)) / 2.0f, (r8.x - pm.M(84.0f)) - r1.getTextView().getPaint().measureText(r2))) goto L80;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:72:0x01bc  */
    @Override // vb9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void t(rc9 rc9Var, int i) {
        of6 of6Var;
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
        xbf xbfVar = null;
        charSequence = null;
        e eVar = this.f;
        switch (b) {
            case 0:
                LanguageSelectActivity languageSelectActivity = (LanguageSelectActivity) eVar;
                int i5 = rc9Var.f;
                View view = rc9Var.a;
                if (i5 == 0) {
                    if (!z3) {
                        i4 -= languageSelectActivity.s;
                    }
                    use useVar = (use) view;
                    useVar.c();
                    if (!z3) {
                        if (!languageSelectActivity.h.isEmpty() && i4 >= 0 && i4 < languageSelectActivity.h.size()) {
                            of6Var = (of6) languageSelectActivity.h.get(i4);
                            break;
                        } else {
                            if (!languageSelectActivity.h.isEmpty()) {
                                i4 = os2.l(1, i4, languageSelectActivity.h);
                            }
                            of6Var = (i4 < 0 || i4 >= languageSelectActivity.f.size()) ? null : (of6) languageSelectActivity.f.get(i4);
                            break;
                        }
                    } else {
                        of6Var = (i4 < 0 || i4 >= languageSelectActivity.e.size()) ? null : (of6) languageSelectActivity.e.get(i4);
                        break;
                    }
                    if (of6Var != null) {
                        boolean h = of6Var.h();
                        String str = of6Var.a;
                        if (h) {
                            useVar.b(String.format("%1$s (%2$s)", str, rf6.M0(2131748693, null)), of6Var.b, !z);
                        } else {
                            useVar.b(str, of6Var.b, !z);
                        }
                    }
                    useVar.setChecked(of6Var == rf6.D0().B);
                    break;
                } else {
                    switch (i5) {
                        case 2:
                            vre vreVar = (vre) view;
                            View view2 = vreVar.e;
                            TextView textView = vreVar.d;
                            TextView textView2 = vreVar.c;
                            boolean z4 = vreVar.L;
                            boolean z5 = rf6.a0;
                            if (z4 != z5) {
                                vreVar.L = z5;
                                textView2.setGravity((z5 ? 5 : 3) | 16);
                                vreVar.removeView(textView2);
                                boolean z6 = rf6.a0;
                                vreVar.addView(textView2, g2i.d(-1, -1.0f, (z6 ? 5 : 3) | 48, z6 ? 70.0f : vreVar.I, 0.0f, z6 ? vreVar.I : 70.0f, 0.0f));
                                textView.setGravity(rf6.a0 ? 5 : 3);
                                vreVar.removeView(textView);
                                boolean z7 = rf6.a0;
                                vreVar.addView(textView, g2i.d(-2, -2.0f, (z7 ? 5 : 3) | 48, z7 ? 64.0f : vreVar.I, 36.0f, z7 ? vreVar.I : 64.0f, 0.0f));
                                vreVar.removeView(view2);
                                vreVar.addView(view2, g2i.d(37, 20.0f, (rf6.a0 ? 3 : 5) | 16, 22.0f, 0.0f, 22.0f, 0.0f));
                            }
                            i2 = languageSelectActivity.manualTranslationPosition;
                            if (i4 != i2) {
                                i3 = languageSelectActivity.autoTranslationPosition;
                                if (i4 == i3) {
                                    CharSequence M0 = rf6.M0(2131744849, null);
                                    boolean y = languageSelectActivity.getMessagesController().o4.y();
                                    if (!languageSelectActivity.getMessagesController().o4.w() && !languageSelectActivity.getMessagesController().o4.y()) {
                                        r6 = false;
                                    }
                                    vreVar.f(M0, y, r6);
                                    vreVar.setCheckBoxIcon(languageSelectActivity.getUserConfig().p() ? 0 : R.drawable.permission_locked);
                                    break;
                                }
                            } else {
                                vreVar.f(rf6.M0(2131744850, null), languageSelectActivity.getMessagesController().o4.w(), true);
                                vreVar.setCheckBoxIcon(0);
                                break;
                            }
                            break;
                        case 3:
                            ((xi5) view).setText(rf6.M0(2131748696, null));
                            break;
                        case 4:
                            pte pteVar = (pte) view;
                            pteVar.d();
                            HashSet j0 = mi9.j0();
                            String M02 = rf6.M0(2131751281, null);
                            try {
                                boolean[] zArr = new boolean[1];
                                if (j0.size() != 0) {
                                    if (j0.size() != 1) {
                                        Iterator it = j0.iterator();
                                        StringBuilder sb2 = new StringBuilder();
                                        Object[] objArr = true;
                                        while (it.hasNext()) {
                                            String str2 = (String) it.next();
                                            if (objArr == false) {
                                                sb2.append(", ");
                                            }
                                            String A0 = paf.A0(paf.H0(str2, zArr, null));
                                            if (A0 != null) {
                                                sb2.append(A0);
                                                objArr = false;
                                            }
                                        }
                                        sb = sb2.toString();
                                        try {
                                            float measureText = pteVar.getValueTextView().getPaint().measureText(sb);
                                            Point point = pm.q;
                                            break;
                                        } catch (Exception unused) {
                                            break;
                                        }
                                    } else {
                                        charSequence = paf.A0(paf.H0((String) j0.iterator().next(), zArr, null));
                                    }
                                } else {
                                    charSequence = "";
                                }
                            } catch (Exception unused2) {
                            }
                            if (charSequence == null) {
                                charSequence = String.format(rf6.J0(j0.size(), "Languages"), Integer.valueOf(j0.size()));
                            }
                            pteVar.c(M02, charSequence, true, false);
                            break;
                        case 5:
                            ((pte) view).d();
                            break;
                        case 6:
                            hse hseVar = (hse) view;
                            wf1 wf1Var = hseVar.a;
                            boolean z8 = hseVar.n;
                            boolean z9 = rf6.a0;
                            if (z8 != z9) {
                                hseVar.n = z9;
                                wf1Var.setGravity(z9 ? 5 : 3);
                                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) wf1Var.getLayoutParams();
                                layoutParams.gravity = (rf6.a0 ? 5 : 3) | 48;
                                wf1Var.setLayoutParams(layoutParams);
                            }
                            if (i4 != 0) {
                                hseVar.setTopPadding(0);
                                hseVar.setBottomPadding(16);
                                break;
                            } else {
                                hseVar.setText(rf6.M0(2131743367, null));
                                hseVar.setTopPadding(11);
                                hseVar.setBottomPadding(16);
                                break;
                            }
                        case 7:
                            rre rreVar = (rre) view;
                            if (i4 != languageSelectActivity.n) {
                                rreVar.o(R.drawable.outline_ai_translate2, rf6.M0(2131748686, null), false);
                                rreVar.setSubtitle(rf6.M0(2131748685, null));
                                break;
                            } else {
                                rreVar.o(R.drawable.msg2_speech, rf6.M0(2131748679, null), languageSelectActivity.r >= 0);
                                rreVar.setSubtitle(rf6.M0(2131744748, null));
                                break;
                            }
                    }
                }
                break;
            default:
                mi9 mi9Var = (mi9) eVar;
                int i6 = rc9Var.f;
                View view3 = rc9Var.a;
                if (i6 == 0) {
                    wre wreVar = (wre) view3;
                    if (z3) {
                        if (i4 >= 0 && i4 < mi9Var.f.size()) {
                            xbfVar = (xbf) mi9Var.f.get(i4);
                        }
                        break;
                    } else {
                        int i7 = mi9Var.e;
                        if (i7 >= 0 && i4 > i7) {
                            i4--;
                        }
                        if (i4 >= 0 && i4 < mi9Var.h.size()) {
                            xbfVar = (xbf) mi9Var.h.get(i4);
                            break;
                        }
                        z2 = false;
                    }
                    if (xbfVar != null) {
                        String str3 = xbfVar.c;
                        if (str3 == null) {
                            str3 = xbfVar.b;
                        }
                        wreVar.b(str3, xbfVar.b, false, !z2);
                        wreVar.setChecked(mi9Var.r.contains(xbfVar.a));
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
        pteVar.c(M02, charSequence, true, false);
    }

    @Override // vb9
    public final rc9 x(ViewGroup viewGroup, int i) {
        View view;
        View view2;
        byte b = this.c;
        Context context = this.d;
        switch (b) {
            case 0:
                if (i != 0) {
                    switch (i) {
                        case 2:
                            view = new vre(context);
                            break;
                        case 3:
                            view = new xi5(context);
                            break;
                        case 4:
                        case 5:
                            view = new pte(context);
                            break;
                        case 6:
                            view = new hse(context);
                            break;
                        case 7:
                            rre rreVar = new rre(context);
                            rreVar.g(ave.D5, ave.A6);
                            rreVar.s = 64;
                            rreVar.x = (byte) 60;
                            rreVar.y = 20;
                            view = rreVar;
                            break;
                        default:
                            view = new iga(context, (dd8) null);
                            break;
                    }
                } else {
                    use useVar = new use(context);
                    useVar.e = 50;
                    useVar.n = (byte) 21;
                    TextView textView = new TextView(context);
                    useVar.a = textView;
                    bwe.X(textView, ave.A6, null);
                    qp8.x(textView, 1, 16.0f, 1, 1);
                    textView.setSingleLine(true);
                    textView.setGravity((rf6.a0 ? 5 : 3) | 16);
                    TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
                    textView.setEllipsize(truncateAt);
                    boolean z = rf6.a0;
                    useVar.addView(textView, g2i.d(-1, -1.0f, (z ? 5 : 3) | 48, z ? 21.0f : 64.0f, 0.0f, z ? 64.0f : 21.0f, 0.0f));
                    TextView textView2 = new TextView(context);
                    useVar.b = textView2;
                    bwe.X(textView2, ave.t6, null);
                    textView2.setTextSize(1, 13.0f);
                    textView2.setGravity(rf6.a0 ? 5 : 3);
                    textView2.setLines(1);
                    textView2.setMaxLines(1);
                    textView2.setSingleLine(true);
                    textView2.setPadding(0, 0, 0, 0);
                    textView2.setEllipsize(truncateAt);
                    boolean z2 = rf6.a0;
                    useVar.addView(textView2, g2i.d(-2, -2.0f, (z2 ? 5 : 3) | 48, z2 ? 21.0f : 64.0f, 36.0f, z2 ? 64.0f : 21.0f, 0.0f));
                    RadioButton radioButton = new RadioButton(context);
                    useVar.c = radioButton;
                    radioButton.setSize(pm.M(20.0f));
                    bwe.O(radioButton, ave.a7, ave.b7, null);
                    useVar.addView(radioButton, g2i.d(20, 20.0f, (rf6.a0 ? 5 : 3) | 16, 22.0f, 0.0f, 22.0f, 0.0f));
                    useVar.h = rf6.a0;
                    useVar.setClipChildren(false);
                    view = useVar;
                }
                return new bb9(view);
            default:
                if (i == 0) {
                    view2 = new wre(context);
                } else if (i != 2) {
                    view2 = new iga(context, (dd8) null);
                } else {
                    xi5 xi5Var = new xi5(context);
                    xi5Var.setText(rf6.M0(2131752047, null));
                    view2 = xi5Var;
                }
                return new bb9(view2);
        }
    }

    @Override // vb9
    public final void y(rc9 rc9Var) {
        switch (this.c) {
            case 0:
                View view = rc9Var.a;
                if (view instanceof use) {
                    ((use) view).c();
                    break;
                }
                break;
        }
    }
}
