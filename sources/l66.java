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

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class l66 extends jf9 {
    public final /* synthetic */ byte c;
    public final Context d;
    public final boolean e;
    public final /* synthetic */ e f;

    public /* synthetic */ l66(e eVar, Context context, boolean z, byte b) {
        this.c = b;
        this.f = eVar;
        this.d = context;
        this.e = z;
    }

    @Override // jf9
    public final boolean D(kg9 kg9Var) {
        switch (this.c) {
            case 0:
                int i = kg9Var.f;
                if (i == 0 || i == 4 || i == 5 || i == 2) {
                    break;
                }
                break;
            default:
                if (kg9Var.f == 0) {
                    break;
                }
                break;
        }
        return true;
    }

    @Override // of9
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
                    if (languageSelectActivity.getMessagesController().Q2() && !languageSelectActivity.getMessagesController().T3()) {
                        i2++;
                    }
                    if (languageSelectActivity.n0() || languageSelectActivity.o0()) {
                        i2++;
                    }
                    i = i2 + 1;
                } else {
                    i = 1;
                }
                int size = languageSelectActivity.f.size() + i + 1;
                return !languageSelectActivity.h.isEmpty() ? size + languageSelectActivity.h.size() + 1 : size;
            default:
                gm9 gm9Var = (gm9) eVar;
                if (!z) {
                    return gm9Var.h.size() + (gm9Var.e < 0 ? 0 : 1);
                }
                ArrayList arrayList2 = gm9Var.f;
                if (arrayList2 != null) {
                    return arrayList2.size();
                }
                return 0;
        }
    }

    @Override // of9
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
                            if (!languageSelectActivity.getMessagesController().Q2() || languageSelectActivity.getMessagesController().T3()) {
                                languageSelectActivity.autoTranslationPosition = -1;
                            } else {
                                int i5 = i3 - 1;
                                if (i3 == 0) {
                                    languageSelectActivity.autoTranslationPosition = i;
                                } else {
                                    i3 = i5;
                                }
                            }
                            if (languageSelectActivity.n0() || languageSelectActivity.o0()) {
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
                if (z || i != ((gm9) eVar).e) {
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
    
        if (r4 <= java.lang.Math.min((r8.x - nm.M(34.0f)) / 2.0f, (r8.x - nm.M(84.0f)) - r1.getTextView().getPaint().measureText(r2))) goto L79;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:71:0x0189  */
    @Override // of9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void t(kg9 kg9Var, int i) {
        hi6 hi6Var;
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
        a0f a0fVar = null;
        charSequence = null;
        e eVar = this.f;
        switch (b) {
            case 0:
                LanguageSelectActivity languageSelectActivity = (LanguageSelectActivity) eVar;
                int i5 = kg9Var.f;
                View view = kg9Var.a;
                if (i5 == 0) {
                    if (!z3) {
                        i4 -= languageSelectActivity.r;
                    }
                    wge wgeVar = (wge) view;
                    wgeVar.c();
                    if (!z3) {
                        if (!languageSelectActivity.h.isEmpty() && i4 >= 0 && i4 < languageSelectActivity.h.size()) {
                            hi6Var = (hi6) languageSelectActivity.h.get(i4);
                            break;
                        } else {
                            if (!languageSelectActivity.h.isEmpty()) {
                                i4 = du2.l(1, i4, languageSelectActivity.h);
                            }
                            hi6Var = (i4 < 0 || i4 >= languageSelectActivity.f.size()) ? null : (hi6) languageSelectActivity.f.get(i4);
                            break;
                        }
                    } else {
                        hi6Var = (i4 < 0 || i4 >= languageSelectActivity.e.size()) ? null : (hi6) languageSelectActivity.e.get(i4);
                        break;
                    }
                    if (hi6Var != null) {
                        boolean h = hi6Var.h();
                        String str = hi6Var.a;
                        if (h) {
                            wgeVar.b(String.format("%1$s (%2$s)", str, ki6.M0(2131748693, null)), hi6Var.b, !z);
                        } else {
                            wgeVar.b(str, hi6Var.b, !z);
                        }
                    }
                    wgeVar.setChecked(hi6Var == ki6.D0().B);
                    break;
                } else {
                    if (i5 == 2) {
                        xfe xfeVar = (xfe) view;
                        View view2 = xfeVar.e;
                        TextView textView = xfeVar.d;
                        TextView textView2 = xfeVar.c;
                        boolean z4 = xfeVar.L;
                        boolean z5 = ki6.a0;
                        if (z4 != z5) {
                            xfeVar.L = z5;
                            textView2.setGravity((z5 ? 5 : 3) | 16);
                            xfeVar.removeView(textView2);
                            boolean z6 = ki6.a0;
                            xfeVar.addView(textView2, nqh.d(-1, -1.0f, (z6 ? 5 : 3) | 48, z6 ? 70.0f : xfeVar.I, 0.0f, z6 ? xfeVar.I : 70.0f, 0.0f));
                            textView.setGravity(ki6.a0 ? 5 : 3);
                            xfeVar.removeView(textView);
                            boolean z7 = ki6.a0;
                            xfeVar.addView(textView, nqh.d(-2, -2.0f, (z7 ? 5 : 3) | 48, z7 ? 64.0f : xfeVar.I, 36.0f, z7 ? xfeVar.I : 64.0f, 0.0f));
                            xfeVar.removeView(view2);
                            xfeVar.addView(view2, nqh.d(37, 20.0f, (ki6.a0 ? 3 : 5) | 16, 22.0f, 0.0f, 22.0f, 0.0f));
                        }
                        i2 = languageSelectActivity.manualTranslationPosition;
                        if (i4 != i2) {
                            i3 = languageSelectActivity.autoTranslationPosition;
                            if (i4 == i3) {
                                CharSequence M0 = ki6.M0(2131744882, null);
                                boolean n0 = languageSelectActivity.n0();
                                if (!languageSelectActivity.o0() && !languageSelectActivity.n0()) {
                                    r6 = false;
                                }
                                xfeVar.f(M0, n0, r6);
                                xfeVar.setCheckBoxIcon(languageSelectActivity.getUserConfig().p() ? 0 : R.drawable.permission_locked);
                                break;
                            }
                        } else {
                            xfeVar.f(ki6.M0(2131744883, null), languageSelectActivity.o0(), true);
                            xfeVar.setCheckBoxIcon(0);
                            break;
                        }
                    } else if (i5 == 3) {
                        ((zl5) view).setText(ki6.M0((i4 == 0 && (languageSelectActivity.getMessagesController().R2() || languageSelectActivity.getMessagesController().Q2())) ? 2131743404 : 2131748696, null));
                        break;
                    } else if (i5 == 4) {
                        rhe rheVar = (rhe) view;
                        rheVar.d();
                        HashSet k0 = gm9.k0();
                        String M02 = ki6.M0(2131751281, null);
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
                                        String B0 = yye.B0(yye.G0(str2, zArr, null));
                                        if (B0 != null) {
                                            sb2.append(B0);
                                            objArr = false;
                                        }
                                    }
                                    sb = sb2.toString();
                                    try {
                                        float measureText = rheVar.getValueTextView().getPaint().measureText(sb);
                                        Point point = nm.q;
                                        break;
                                    } catch (Exception unused) {
                                        break;
                                    }
                                } else {
                                    charSequence = yye.B0(yye.G0((String) k0.iterator().next(), zArr, null));
                                }
                            } else {
                                charSequence = "";
                            }
                        } catch (Exception unused2) {
                        }
                        if (charSequence == null) {
                            charSequence = String.format(ki6.J0(k0.size(), "Languages"), Integer.valueOf(k0.size()));
                        }
                        rheVar.c(M02, charSequence, true, false);
                        break;
                    } else if (i5 == 5) {
                        ((rhe) view).d();
                        break;
                    } else if (i5 == 6) {
                        jge jgeVar = (jge) view;
                        kg1 kg1Var = jgeVar.a;
                        boolean z8 = jgeVar.n;
                        boolean z9 = ki6.a0;
                        if (z8 != z9) {
                            jgeVar.n = z9;
                            kg1Var.setGravity(z9 ? 5 : 3);
                            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) kg1Var.getLayoutParams();
                            layoutParams.gravity = (ki6.a0 ? 5 : 3) | 48;
                            kg1Var.setLayoutParams(layoutParams);
                        }
                        if (i4 != languageSelectActivity.n) {
                            jgeVar.setTopPadding(0);
                            jgeVar.setBottomPadding(16);
                            break;
                        } else {
                            jgeVar.setText(ki6.M0(2131743403, null));
                            jgeVar.setTopPadding(11);
                            jgeVar.setBottomPadding(16);
                            break;
                        }
                    }
                }
                break;
            default:
                gm9 gm9Var = (gm9) eVar;
                int i6 = kg9Var.f;
                View view3 = kg9Var.a;
                if (i6 == 0) {
                    yfe yfeVar = (yfe) view3;
                    if (z3) {
                        if (i4 >= 0 && i4 < gm9Var.f.size()) {
                            a0fVar = (a0f) gm9Var.f.get(i4);
                        }
                        break;
                    } else {
                        int i7 = gm9Var.e;
                        if (i7 >= 0 && i4 > i7) {
                            i4--;
                        }
                        if (i4 >= 0 && i4 < gm9Var.h.size()) {
                            a0fVar = (a0f) gm9Var.h.get(i4);
                            break;
                        }
                        z2 = false;
                    }
                    if (a0fVar != null) {
                        String str3 = a0fVar.c;
                        if (str3 == null) {
                            str3 = a0fVar.b;
                        }
                        yfeVar.b(str3, a0fVar.b, false, !z2);
                        yfeVar.setChecked(gm9Var.r.contains(a0fVar.a));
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
        rheVar.c(M02, charSequence, true, false);
    }

    @Override // of9
    public final kg9 x(ViewGroup viewGroup, int i) {
        View view;
        View view2;
        byte b = this.c;
        Context context = this.d;
        switch (b) {
            case 0:
                if (i != 0) {
                    view = i != 2 ? i != 3 ? (i == 4 || i == 5) ? new rhe(context) : i != 6 ? new yka(context, (g59) null) : new jge(context) : new zl5(context) : new xfe(context);
                } else {
                    wge wgeVar = new wge(context);
                    wgeVar.e = 50;
                    wgeVar.n = (byte) 21;
                    TextView textView = new TextView(context);
                    wgeVar.a = textView;
                    cke.X(textView, aje.A6, null);
                    vs8.x(textView, 1, 16.0f, 1, 1);
                    textView.setSingleLine(true);
                    textView.setGravity((ki6.a0 ? 5 : 3) | 16);
                    TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
                    textView.setEllipsize(truncateAt);
                    boolean z = ki6.a0;
                    wgeVar.addView(textView, nqh.d(-1, -1.0f, (z ? 5 : 3) | 48, z ? 21.0f : 64.0f, 0.0f, z ? 64.0f : 21.0f, 0.0f));
                    TextView textView2 = new TextView(context);
                    wgeVar.b = textView2;
                    cke.X(textView2, aje.t6, null);
                    textView2.setTextSize(1, 13.0f);
                    textView2.setGravity(ki6.a0 ? 5 : 3);
                    textView2.setLines(1);
                    textView2.setMaxLines(1);
                    textView2.setSingleLine(true);
                    textView2.setPadding(0, 0, 0, 0);
                    textView2.setEllipsize(truncateAt);
                    boolean z2 = ki6.a0;
                    wgeVar.addView(textView2, nqh.d(-2, -2.0f, (z2 ? 5 : 3) | 48, z2 ? 21.0f : 64.0f, 36.0f, z2 ? 64.0f : 21.0f, 0.0f));
                    RadioButton radioButton = new RadioButton(context);
                    wgeVar.c = radioButton;
                    radioButton.setSize(nm.M(20.0f));
                    cke.O(radioButton, aje.a7, aje.b7, null);
                    wgeVar.addView(radioButton, nqh.d(20, 20.0f, (ki6.a0 ? 5 : 3) | 16, 22.0f, 0.0f, 22.0f, 0.0f));
                    wgeVar.h = ki6.a0;
                    wgeVar.setClipChildren(false);
                    view = wgeVar;
                }
                return new ue9(view);
            default:
                if (i == 0) {
                    view2 = new yfe(context);
                } else if (i != 2) {
                    view2 = new yka(context, (g59) null);
                } else {
                    zl5 zl5Var = new zl5(context);
                    zl5Var.setText(ki6.M0(2131752047, null));
                    view2 = zl5Var;
                }
                return new ue9(view2);
        }
    }

    @Override // of9
    public final void y(kg9 kg9Var) {
        switch (this.c) {
            case 0:
                View view = kg9Var.a;
                if (view instanceof wge) {
                    ((wge) view).c();
                    break;
                }
                break;
        }
    }
}
