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

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class rc6 extends to9 {
    public final /* synthetic */ byte c;
    public final Context d;
    public final boolean e;
    public final /* synthetic */ e f;

    public /* synthetic */ rc6(e eVar, Context context, boolean z, byte b) {
        this.c = b;
        this.f = eVar;
        this.d = context;
        this.e = z;
    }

    @Override // to9
    public final boolean D(vp9 vp9Var) {
        switch (this.c) {
            case 0:
                int i = vp9Var.f;
                if (i == 0 || i == 4 || i == 5 || i == 2) {
                    break;
                }
                break;
            default:
                if (vp9Var.f == 0) {
                    break;
                }
                break;
        }
        return true;
    }

    @Override // zo9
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
                if (languageSelectActivity.getMessagesController().Q2() || languageSelectActivity.getMessagesController().P2()) {
                    int i2 = languageSelectActivity.getMessagesController().Q2() ? 3 : 2;
                    if (languageSelectActivity.getMessagesController().P2() && !languageSelectActivity.getMessagesController().R3()) {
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
                rv9 rv9Var = (rv9) eVar;
                if (!z) {
                    return rv9Var.h.size() + (rv9Var.e < 0 ? 0 : 1);
                }
                ArrayList arrayList2 = rv9Var.f;
                if (arrayList2 != null) {
                    return arrayList2.size();
                }
                return 0;
        }
    }

    @Override // zo9
    public final int d(int i) {
        int i2;
        byte b = this.c;
        e eVar = this.f;
        boolean z = this.e;
        switch (b) {
            case 0:
                LanguageSelectActivity languageSelectActivity = (LanguageSelectActivity) eVar;
                if (!z) {
                    if (languageSelectActivity.getMessagesController().Q2() || languageSelectActivity.getMessagesController().P2()) {
                        int i3 = i - 1;
                        if (i != 0) {
                            if (languageSelectActivity.getMessagesController().Q2()) {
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
                            if (!languageSelectActivity.getMessagesController().P2() || languageSelectActivity.getMessagesController().R3()) {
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
                if (z || i != ((rv9) eVar).e) {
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
    @Override // zo9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void t(vp9 vp9Var, int i) {
        uo6 uo6Var;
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
        zpc zpcVar = null;
        charSequence = null;
        e eVar = this.f;
        switch (b) {
            case 0:
                LanguageSelectActivity languageSelectActivity = (LanguageSelectActivity) eVar;
                int i5 = vp9Var.f;
                View view = vp9Var.a;
                if (i5 == 0) {
                    if (!z3) {
                        i4 -= languageSelectActivity.r;
                    }
                    g6c g6cVar = (g6c) view;
                    g6cVar.c();
                    if (!z3) {
                        if (!languageSelectActivity.h.isEmpty() && i4 >= 0 && i4 < languageSelectActivity.h.size()) {
                            uo6Var = (uo6) languageSelectActivity.h.get(i4);
                            break;
                        } else {
                            if (!languageSelectActivity.h.isEmpty()) {
                                i4 = ax2.l(1, i4, languageSelectActivity.h);
                            }
                            uo6Var = (i4 < 0 || i4 >= languageSelectActivity.f.size()) ? null : (uo6) languageSelectActivity.f.get(i4);
                            break;
                        }
                    } else {
                        uo6Var = (i4 < 0 || i4 >= languageSelectActivity.e.size()) ? null : (uo6) languageSelectActivity.e.get(i4);
                        break;
                    }
                    if (uo6Var != null) {
                        boolean h = uo6Var.h();
                        String str = uo6Var.a;
                        if (h) {
                            g6cVar.b(String.format("%1$s (%2$s)", str, xo6.M0(2131748690, null)), uo6Var.b, !z);
                        } else {
                            g6cVar.b(str, uo6Var.b, !z);
                        }
                    }
                    g6cVar.setChecked(uo6Var == xo6.D0().B);
                    break;
                } else {
                    if (i5 == 2) {
                        g5c g5cVar = (g5c) view;
                        View view2 = g5cVar.e;
                        TextView textView = g5cVar.d;
                        TextView textView2 = g5cVar.c;
                        boolean z4 = g5cVar.L;
                        boolean z5 = xo6.a0;
                        if (z4 != z5) {
                            g5cVar.L = z5;
                            textView2.setGravity((z5 ? 5 : 3) | 16);
                            g5cVar.removeView(textView2);
                            boolean z6 = xo6.a0;
                            g5cVar.addView(textView2, mgf.d(-1, -1.0f, (z6 ? 5 : 3) | 48, z6 ? 70.0f : g5cVar.I, 0.0f, z6 ? g5cVar.I : 70.0f, 0.0f));
                            textView.setGravity(xo6.a0 ? 5 : 3);
                            g5cVar.removeView(textView);
                            boolean z7 = xo6.a0;
                            g5cVar.addView(textView, mgf.d(-2, -2.0f, (z7 ? 5 : 3) | 48, z7 ? 64.0f : g5cVar.I, 36.0f, z7 ? g5cVar.I : 64.0f, 0.0f));
                            g5cVar.removeView(view2);
                            g5cVar.addView(view2, mgf.d(37, 20.0f, (xo6.a0 ? 3 : 5) | 16, 22.0f, 0.0f, 22.0f, 0.0f));
                        }
                        i2 = languageSelectActivity.manualTranslationPosition;
                        if (i4 != i2) {
                            i3 = languageSelectActivity.autoTranslationPosition;
                            if (i4 == i3) {
                                CharSequence M0 = xo6.M0(2131744879, null);
                                boolean m0 = languageSelectActivity.m0();
                                if (!languageSelectActivity.n0() && !languageSelectActivity.m0()) {
                                    r6 = false;
                                }
                                g5cVar.f(M0, m0, r6);
                                g5cVar.setCheckBoxIcon(languageSelectActivity.getUserConfig().p() ? 0 : R.drawable.permission_locked);
                                break;
                            }
                        } else {
                            g5cVar.f(xo6.M0(2131744880, null), languageSelectActivity.n0(), true);
                            g5cVar.setCheckBoxIcon(0);
                            break;
                        }
                    } else if (i5 == 3) {
                        ((xr5) view).setText(xo6.M0((i4 == 0 && (languageSelectActivity.getMessagesController().Q2() || languageSelectActivity.getMessagesController().P2())) ? 2131743401 : 2131748693, null));
                        break;
                    } else if (i5 == 4) {
                        b7c b7cVar = (b7c) view;
                        b7cVar.d();
                        HashSet j0 = rv9.j0();
                        String M02 = xo6.M0(2131751281, null);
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
                                        String B0 = voc.B0(voc.G0(str2, zArr, null));
                                        if (B0 != null) {
                                            sb2.append(B0);
                                            objArr = false;
                                        }
                                    }
                                    sb = sb2.toString();
                                    try {
                                        float measureText = b7cVar.getValueTextView().getPaint().measureText(sb);
                                        Point point = cn.q;
                                        break;
                                    } catch (Exception unused) {
                                        break;
                                    }
                                } else {
                                    charSequence = voc.B0(voc.G0((String) j0.iterator().next(), zArr, null));
                                }
                            } else {
                                charSequence = "";
                            }
                        } catch (Exception unused2) {
                        }
                        if (charSequence == null) {
                            charSequence = String.format(xo6.J0(j0.size(), "Languages"), Integer.valueOf(j0.size()));
                        }
                        b7cVar.c(M02, charSequence, true, false);
                        break;
                    } else if (i5 == 5) {
                        ((b7c) view).d();
                        break;
                    } else if (i5 == 6) {
                        s5c s5cVar = (s5c) view;
                        yh1 yh1Var = s5cVar.a;
                        boolean z8 = s5cVar.n;
                        boolean z9 = xo6.a0;
                        if (z8 != z9) {
                            s5cVar.n = z9;
                            yh1Var.setGravity(z9 ? 5 : 3);
                            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) yh1Var.getLayoutParams();
                            layoutParams.gravity = (xo6.a0 ? 5 : 3) | 48;
                            yh1Var.setLayoutParams(layoutParams);
                        }
                        if (i4 != languageSelectActivity.n) {
                            s5cVar.setTopPadding(0);
                            s5cVar.setBottomPadding(16);
                            break;
                        } else {
                            s5cVar.setText(xo6.M0(2131743400, null));
                            s5cVar.setTopPadding(11);
                            s5cVar.setBottomPadding(16);
                            break;
                        }
                    }
                }
                break;
            default:
                rv9 rv9Var = (rv9) eVar;
                int i6 = vp9Var.f;
                View view3 = vp9Var.a;
                if (i6 == 0) {
                    h5c h5cVar = (h5c) view3;
                    if (z3) {
                        if (i4 >= 0 && i4 < rv9Var.f.size()) {
                            zpcVar = (zpc) rv9Var.f.get(i4);
                        }
                        break;
                    } else {
                        int i7 = rv9Var.e;
                        if (i7 >= 0 && i4 > i7) {
                            i4--;
                        }
                        if (i4 >= 0 && i4 < rv9Var.h.size()) {
                            zpcVar = (zpc) rv9Var.h.get(i4);
                            break;
                        }
                        z2 = false;
                    }
                    if (zpcVar != null) {
                        String str3 = zpcVar.c;
                        if (str3 == null) {
                            str3 = zpcVar.b;
                        }
                        h5cVar.b(str3, zpcVar.b, false, !z2);
                        h5cVar.setChecked(rv9Var.r.contains(zpcVar.a));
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
        b7cVar.c(M02, charSequence, true, false);
    }

    @Override // zo9
    public final vp9 x(ViewGroup viewGroup, int i) {
        View view;
        View view2;
        byte b = this.c;
        Context context = this.d;
        switch (b) {
            case 0:
                if (i != 0) {
                    view = i != 2 ? i != 3 ? (i == 4 || i == 5) ? new b7c(context) : i != 6 ? new qva(context, (dg9) null) : new s5c(context) : new xr5(context) : new g5c(context);
                } else {
                    g6c g6cVar = new g6c(context);
                    g6cVar.e = 50;
                    g6cVar.n = (byte) 21;
                    TextView textView = new TextView(context);
                    g6cVar.a = textView;
                    n9c.X(textView, l8c.A6, null);
                    j19.x(textView, 1, 16.0f, 1, 1);
                    textView.setSingleLine(true);
                    textView.setGravity((xo6.a0 ? 5 : 3) | 16);
                    TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
                    textView.setEllipsize(truncateAt);
                    boolean z = xo6.a0;
                    g6cVar.addView(textView, mgf.d(-1, -1.0f, (z ? 5 : 3) | 48, z ? 21.0f : 64.0f, 0.0f, z ? 64.0f : 21.0f, 0.0f));
                    TextView textView2 = new TextView(context);
                    g6cVar.b = textView2;
                    n9c.X(textView2, l8c.t6, null);
                    textView2.setTextSize(1, 13.0f);
                    textView2.setGravity(xo6.a0 ? 5 : 3);
                    textView2.setLines(1);
                    textView2.setMaxLines(1);
                    textView2.setSingleLine(true);
                    textView2.setPadding(0, 0, 0, 0);
                    textView2.setEllipsize(truncateAt);
                    boolean z2 = xo6.a0;
                    g6cVar.addView(textView2, mgf.d(-2, -2.0f, (z2 ? 5 : 3) | 48, z2 ? 21.0f : 64.0f, 36.0f, z2 ? 64.0f : 21.0f, 0.0f));
                    RadioButton radioButton = new RadioButton(context);
                    g6cVar.c = radioButton;
                    radioButton.setSize(cn.M(20.0f));
                    n9c.O(radioButton, l8c.a7, l8c.b7, null);
                    g6cVar.addView(radioButton, mgf.d(20, 20.0f, (xo6.a0 ? 5 : 3) | 16, 22.0f, 0.0f, 22.0f, 0.0f));
                    g6cVar.h = xo6.a0;
                    g6cVar.setClipChildren(false);
                    view = g6cVar;
                }
                return new eo9(view);
            default:
                if (i == 0) {
                    view2 = new h5c(context);
                } else if (i != 2) {
                    view2 = new qva(context, (dg9) null);
                } else {
                    xr5 xr5Var = new xr5(context);
                    xr5Var.setText(xo6.M0(2131752047, null));
                    view2 = xr5Var;
                }
                return new eo9(view2);
        }
    }

    @Override // zo9
    public final void y(vp9 vp9Var) {
        switch (this.c) {
            case 0:
                View view = vp9Var.a;
                if (view instanceof g6c) {
                    ((g6c) view).c();
                    break;
                }
                break;
        }
    }
}
