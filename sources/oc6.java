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
import org.telegram.ui.LanguageSelectActivity;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class oc6 extends tn9 {
    public final /* synthetic */ byte c;
    public final Context d;
    public final boolean e;
    public final /* synthetic */ e f;

    public /* synthetic */ oc6(e eVar, Context context, boolean z, byte b) {
        this.c = b;
        this.f = eVar;
        this.d = context;
        this.e = z;
    }

    @Override // tn9
    public final boolean D(vo9 vo9Var) {
        switch (this.c) {
            case 0:
                int i = vo9Var.f;
                if (i == 0 || i == 4 || i == 5 || i == 2) {
                    break;
                }
                break;
            default:
                if (vo9Var.f == 0) {
                    break;
                }
                break;
        }
        return true;
    }

    @Override // zn9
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
                if (languageSelectActivity.getMessagesController().R2() || languageSelectActivity.getMessagesController().Q2()) {
                    int i2 = languageSelectActivity.getMessagesController().R2() ? 3 : 2;
                    if (languageSelectActivity.getMessagesController().Q2() && !languageSelectActivity.getMessagesController().S3()) {
                        i2++;
                    }
                    if (languageSelectActivity.m0() || languageSelectActivity.n0()) {
                        i2++;
                    }
                    i = i2 + 1;
                } else {
                    i = 1;
                }
                int size = languageSelectActivity.f.size() + i + 1;
                return !languageSelectActivity.h.isEmpty() ? size + languageSelectActivity.h.size() + 1 : size;
            default:
                ru9 ru9Var = (ru9) eVar;
                if (!z) {
                    return ru9Var.h.size() + (ru9Var.e < 0 ? 0 : 1);
                }
                ArrayList arrayList2 = ru9Var.f;
                if (arrayList2 != null) {
                    return arrayList2.size();
                }
                return 0;
        }
    }

    @Override // zn9
    public final int d(int i) {
        int i2;
        byte b = this.c;
        e eVar = this.f;
        boolean z = this.e;
        switch (b) {
            case 0:
                LanguageSelectActivity languageSelectActivity = (LanguageSelectActivity) eVar;
                if (!z) {
                    if (languageSelectActivity.getMessagesController().R2() || languageSelectActivity.getMessagesController().Q2()) {
                        int i3 = i - 1;
                        if (i != 0) {
                            if (languageSelectActivity.getMessagesController().R2()) {
                                int i4 = i - 2;
                                if (i3 == 0) {
                                    languageSelectActivity.manualTranslationPosition = i;
                                    break;
                                } else {
                                    i3 = i4;
                                }
                            } else {
                                languageSelectActivity.manualTranslationPosition = -1;
                            }
                            if (!languageSelectActivity.getMessagesController().Q2() || languageSelectActivity.getMessagesController().S3()) {
                                languageSelectActivity.autoTranslationPosition = -1;
                            } else {
                                int i5 = i3 - 1;
                                if (i3 == 0) {
                                    languageSelectActivity.autoTranslationPosition = i;
                                } else {
                                    i3 = i5;
                                }
                            }
                            if (languageSelectActivity.m0() || languageSelectActivity.n0()) {
                                languageSelectActivity.doNotTranslatePosition = i;
                                int i6 = i3 - 1;
                                if (i3 != 0) {
                                    i3 = i6;
                                }
                            }
                            i2 = i3 - 1;
                            if (i3 == 0) {
                                languageSelectActivity.n = i;
                                break;
                            }
                        }
                    } else {
                        i2 = i;
                    }
                    int i7 = i2 - 1;
                    if (i2 != 0) {
                        if (!languageSelectActivity.h.isEmpty()) {
                            if (i7 != languageSelectActivity.h.size()) {
                                if (i7 == languageSelectActivity.f.size() + languageSelectActivity.h.size() + 1) {
                                }
                            }
                        }
                        if (!languageSelectActivity.h.isEmpty() || i7 != languageSelectActivity.f.size()) {
                            languageSelectActivity.r = i - i7;
                        }
                    }
                }
                break;
            default:
                if (z || i != ((ru9) eVar).e) {
                    break;
                }
                break;
        }
        return 0;
    }

    /* JADX WARN: Code restructure failed: missing block: B:171:0x02dd, code lost:
    
        if (r2 == (r0.e.size() - 1)) goto L171;
     */
    /* JADX WARN: Code restructure failed: missing block: B:172:0x0331, code lost:
    
        r0 = false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x003d, code lost:
    
        if (r2 == (r0.f.size() - 1)) goto L26;
     */
    /* JADX WARN: Code restructure failed: missing block: B:183:0x032f, code lost:
    
        r0 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:191:0x0301, code lost:
    
        if (r2 == (r0.h.size() - 1)) goto L171;
     */
    /* JADX WARN: Code restructure failed: missing block: B:200:0x032d, code lost:
    
        if (r2 == (r0.f.size() - 1)) goto L171;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x0064, code lost:
    
        r2 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x0062, code lost:
    
        if (r2 == (r0.h.size() - 1)) goto L26;
     */
    /* JADX WARN: Code restructure failed: missing block: B:95:0x0184, code lost:
    
        if (r4 <= java.lang.Math.min((r8.x - cn.M(34.0f)) / 2.0f, (r8.x - cn.M(84.0f)) - r1.getTextView().getPaint().measureText(r2))) goto L79;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:71:0x0189  */
    @Override // zn9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void t(vo9 vo9Var, int i) {
        ro6 ro6Var;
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
        qoc qocVar = null;
        charSequence = null;
        e eVar = this.f;
        switch (b) {
            case 0:
                LanguageSelectActivity languageSelectActivity = (LanguageSelectActivity) eVar;
                int i5 = vo9Var.f;
                View view = vo9Var.a;
                if (i5 == 0) {
                    if (!z3) {
                        i4 -= languageSelectActivity.r;
                    }
                    z4c z4cVar = (z4c) view;
                    z4cVar.c();
                    if (!z3) {
                        if (!languageSelectActivity.h.isEmpty() && i4 >= 0 && i4 < languageSelectActivity.h.size()) {
                            ro6Var = (ro6) languageSelectActivity.h.get(i4);
                            break;
                        } else {
                            if (!languageSelectActivity.h.isEmpty()) {
                                i4 = yw2.l(1, i4, languageSelectActivity.h);
                            }
                            ro6Var = (i4 < 0 || i4 >= languageSelectActivity.f.size()) ? null : (ro6) languageSelectActivity.f.get(i4);
                            break;
                        }
                    } else {
                        ro6Var = (i4 < 0 || i4 >= languageSelectActivity.e.size()) ? null : (ro6) languageSelectActivity.e.get(i4);
                        break;
                    }
                    if (ro6Var != null) {
                        boolean h = ro6Var.h();
                        String str = ro6Var.a;
                        if (h) {
                            z4cVar.b(String.format("%1$s (%2$s)", str, uo6.M0(2131748693, null)), ro6Var.b, !z);
                        } else {
                            z4cVar.b(str, ro6Var.b, !z);
                        }
                    }
                    z4cVar.setChecked(ro6Var == uo6.D0().B);
                    break;
                } else {
                    if (i5 == 2) {
                        a4c a4cVar = (a4c) view;
                        View view2 = a4cVar.e;
                        TextView textView = a4cVar.d;
                        TextView textView2 = a4cVar.c;
                        boolean z4 = a4cVar.L;
                        boolean z5 = uo6.a0;
                        if (z4 != z5) {
                            a4cVar.L = z5;
                            textView2.setGravity((z5 ? 5 : 3) | 16);
                            a4cVar.removeView(textView2);
                            boolean z6 = uo6.a0;
                            a4cVar.addView(textView2, eff.d(-1, -1.0f, (z6 ? 5 : 3) | 48, z6 ? 70.0f : a4cVar.I, 0.0f, z6 ? a4cVar.I : 70.0f, 0.0f));
                            textView.setGravity(uo6.a0 ? 5 : 3);
                            a4cVar.removeView(textView);
                            boolean z7 = uo6.a0;
                            a4cVar.addView(textView, eff.d(-2, -2.0f, (z7 ? 5 : 3) | 48, z7 ? 64.0f : a4cVar.I, 36.0f, z7 ? a4cVar.I : 64.0f, 0.0f));
                            a4cVar.removeView(view2);
                            a4cVar.addView(view2, eff.d(37, 20.0f, (uo6.a0 ? 3 : 5) | 16, 22.0f, 0.0f, 22.0f, 0.0f));
                        }
                        i2 = languageSelectActivity.manualTranslationPosition;
                        if (i4 != i2) {
                            i3 = languageSelectActivity.autoTranslationPosition;
                            if (i4 == i3) {
                                CharSequence M0 = uo6.M0(2131744882, null);
                                boolean m0 = languageSelectActivity.m0();
                                if (!languageSelectActivity.n0() && !languageSelectActivity.m0()) {
                                    r6 = false;
                                }
                                a4cVar.f(M0, m0, r6);
                                a4cVar.setCheckBoxIcon(languageSelectActivity.getUserConfig().p() ? 0 : R.drawable.permission_locked);
                                break;
                            }
                        } else {
                            a4cVar.f(uo6.M0(2131744883, null), languageSelectActivity.n0(), true);
                            a4cVar.setCheckBoxIcon(0);
                            break;
                        }
                    } else if (i5 == 3) {
                        ((tr5) view).setText(uo6.M0((i4 == 0 && (languageSelectActivity.getMessagesController().R2() || languageSelectActivity.getMessagesController().Q2())) ? 2131743404 : 2131748696, null));
                        break;
                    } else if (i5 == 4) {
                        u5c u5cVar = (u5c) view;
                        u5cVar.d();
                        HashSet j0 = ru9.j0();
                        String M02 = uo6.M0(2131751281, null);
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
                                        String B0 = onc.B0(onc.G0(str2, zArr, null));
                                        if (B0 != null) {
                                            sb2.append(B0);
                                            objArr = false;
                                        }
                                    }
                                    sb = sb2.toString();
                                    try {
                                        float measureText = u5cVar.getValueTextView().getPaint().measureText(sb);
                                        Point point = cn.q;
                                        break;
                                    } catch (Exception unused) {
                                        break;
                                    }
                                } else {
                                    charSequence = onc.B0(onc.G0((String) j0.iterator().next(), zArr, null));
                                }
                            } else {
                                charSequence = "";
                            }
                        } catch (Exception unused2) {
                        }
                        if (charSequence == null) {
                            charSequence = String.format(uo6.J0(j0.size(), "Languages"), Integer.valueOf(j0.size()));
                        }
                        u5cVar.c(M02, charSequence, true, false);
                        break;
                    } else if (i5 == 5) {
                        ((u5c) view).d();
                        break;
                    } else if (i5 == 6) {
                        m4c m4cVar = (m4c) view;
                        wh1 wh1Var = m4cVar.a;
                        boolean z8 = m4cVar.n;
                        boolean z9 = uo6.a0;
                        if (z8 != z9) {
                            m4cVar.n = z9;
                            wh1Var.setGravity(z9 ? 5 : 3);
                            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) wh1Var.getLayoutParams();
                            layoutParams.gravity = (uo6.a0 ? 5 : 3) | 48;
                            wh1Var.setLayoutParams(layoutParams);
                        }
                        if (i4 != languageSelectActivity.n) {
                            m4cVar.setTopPadding(0);
                            m4cVar.setBottomPadding(16);
                            break;
                        } else {
                            m4cVar.setText(uo6.M0(2131743403, null));
                            m4cVar.setTopPadding(11);
                            m4cVar.setBottomPadding(16);
                            break;
                        }
                    }
                }
                break;
            default:
                ru9 ru9Var = (ru9) eVar;
                int i6 = vo9Var.f;
                View view3 = vo9Var.a;
                if (i6 == 0) {
                    b4c b4cVar = (b4c) view3;
                    if (z3) {
                        if (i4 >= 0 && i4 < ru9Var.f.size()) {
                            qocVar = (qoc) ru9Var.f.get(i4);
                        }
                        break;
                    } else {
                        int i7 = ru9Var.e;
                        if (i7 >= 0 && i4 > i7) {
                            i4--;
                        }
                        if (i4 >= 0 && i4 < ru9Var.h.size()) {
                            qocVar = (qoc) ru9Var.h.get(i4);
                            break;
                        }
                        z2 = false;
                    }
                    if (qocVar != null) {
                        String str3 = qocVar.c;
                        if (str3 == null) {
                            str3 = qocVar.b;
                        }
                        b4cVar.b(str3, qocVar.b, false, !z2);
                        b4cVar.setChecked(ru9Var.r.contains(qocVar.a));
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
        u5cVar.c(M02, charSequence, true, false);
    }

    @Override // zn9
    public final vo9 x(ViewGroup viewGroup, int i) {
        View view;
        View view2;
        byte b = this.c;
        Context context = this.d;
        switch (b) {
            case 0:
                if (i != 0) {
                    view = i != 2 ? i != 3 ? (i == 4 || i == 5) ? new u5c(context) : i != 6 ? new qua(context, (hd9) null) : new m4c(context) : new tr5(context) : new a4c(context);
                } else {
                    z4c z4cVar = new z4c(context);
                    z4cVar.e = 50;
                    z4cVar.n = (byte) 21;
                    TextView textView = new TextView(context);
                    z4cVar.a = textView;
                    f8c.X(textView, d7c.A6, null);
                    k09.x(textView, 1, 16.0f, 1, 1);
                    textView.setSingleLine(true);
                    textView.setGravity((uo6.a0 ? 5 : 3) | 16);
                    TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
                    textView.setEllipsize(truncateAt);
                    boolean z = uo6.a0;
                    z4cVar.addView(textView, eff.d(-1, -1.0f, (z ? 5 : 3) | 48, z ? 21.0f : 64.0f, 0.0f, z ? 64.0f : 21.0f, 0.0f));
                    TextView textView2 = new TextView(context);
                    z4cVar.b = textView2;
                    f8c.X(textView2, d7c.t6, null);
                    textView2.setTextSize(1, 13.0f);
                    textView2.setGravity(uo6.a0 ? 5 : 3);
                    textView2.setLines(1);
                    textView2.setMaxLines(1);
                    textView2.setSingleLine(true);
                    textView2.setPadding(0, 0, 0, 0);
                    textView2.setEllipsize(truncateAt);
                    boolean z2 = uo6.a0;
                    z4cVar.addView(textView2, eff.d(-2, -2.0f, (z2 ? 5 : 3) | 48, z2 ? 21.0f : 64.0f, 36.0f, z2 ? 64.0f : 21.0f, 0.0f));
                    RadioButton radioButton = new RadioButton(context);
                    z4cVar.c = radioButton;
                    radioButton.setSize(cn.M(20.0f));
                    f8c.O(radioButton, d7c.a7, d7c.b7, null);
                    z4cVar.addView(radioButton, eff.d(20, 20.0f, (uo6.a0 ? 5 : 3) | 16, 22.0f, 0.0f, 22.0f, 0.0f));
                    z4cVar.h = uo6.a0;
                    z4cVar.setClipChildren(false);
                    view = z4cVar;
                }
                return new en9(view);
            default:
                if (i == 0) {
                    view2 = new b4c(context);
                } else if (i != 2) {
                    view2 = new qua(context, (hd9) null);
                } else {
                    tr5 tr5Var = new tr5(context);
                    tr5Var.setText(uo6.M0(2131752047, null));
                    view2 = tr5Var;
                }
                return new en9(view2);
        }
    }

    @Override // zn9
    public final void y(vo9 vo9Var) {
        switch (this.c) {
            case 0:
                View view = vo9Var.a;
                if (view instanceof z4c) {
                    ((z4c) view).c();
                    break;
                }
                break;
        }
    }
}
