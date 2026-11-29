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

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class k16 extends t99 {
    public final /* synthetic */ byte c;
    public final Context d;
    public final boolean e;
    public final /* synthetic */ e f;

    public /* synthetic */ k16(e eVar, Context context, boolean z, byte b) {
        this.c = b;
        this.f = eVar;
        this.d = context;
        this.e = z;
    }

    @Override // t99
    public final boolean D(xa9 xa9Var) {
        switch (this.c) {
            case 0:
                int i = xa9Var.f;
                if (i == 0 || i == 4 || i == 5 || i == 2) {
                    break;
                }
                break;
            default:
                if (xa9Var.f == 0) {
                    break;
                }
                break;
        }
        return true;
    }

    @Override // aa9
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
                if (languageSelectActivity.getMessagesController().O2() || languageSelectActivity.getMessagesController().N2()) {
                    int i2 = languageSelectActivity.getMessagesController().O2() ? 3 : 2;
                    if (languageSelectActivity.getMessagesController().N2() && !languageSelectActivity.getMessagesController().N3()) {
                        i2++;
                    }
                    if (languageSelectActivity.f0() || languageSelectActivity.g0()) {
                        i2++;
                    }
                    i = i2 + 1;
                } else {
                    i = 1;
                }
                int size = languageSelectActivity.f.size() + i + 1;
                return !languageSelectActivity.h.isEmpty() ? size + languageSelectActivity.h.size() + 1 : size;
            default:
                yg9 yg9Var = (yg9) eVar;
                if (!z) {
                    return yg9Var.h.size() + (yg9Var.e < 0 ? 0 : 1);
                }
                ArrayList arrayList2 = yg9Var.f;
                if (arrayList2 != null) {
                    return arrayList2.size();
                }
                return 0;
        }
    }

    @Override // aa9
    public final int d(int i) {
        int i2;
        byte b = this.c;
        e eVar = this.f;
        boolean z = this.e;
        switch (b) {
            case 0:
                LanguageSelectActivity languageSelectActivity = (LanguageSelectActivity) eVar;
                if (!z) {
                    if (languageSelectActivity.getMessagesController().O2() || languageSelectActivity.getMessagesController().N2()) {
                        int i3 = i - 1;
                        if (i != 0) {
                            if (languageSelectActivity.getMessagesController().O2()) {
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
                            if (!languageSelectActivity.getMessagesController().N2() || languageSelectActivity.getMessagesController().N3()) {
                                languageSelectActivity.autoTranslationPosition = -1;
                            } else {
                                int i5 = i3 - 1;
                                if (i3 == 0) {
                                    languageSelectActivity.autoTranslationPosition = i;
                                } else {
                                    i3 = i5;
                                }
                            }
                            if (languageSelectActivity.f0() || languageSelectActivity.g0()) {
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
                if (z || i != ((yg9) eVar).e) {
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
    
        if (r4 <= java.lang.Math.min((r8.x - hm.L(34.0f)) / 2.0f, (r8.x - hm.L(84.0f)) - r1.getTextView().getPaint().measureText(r2))) goto L79;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:71:0x0189  */
    @Override // aa9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void t(xa9 xa9Var, int i) {
        ld6 ld6Var;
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
        u7c u7cVar = null;
        charSequence = null;
        e eVar = this.f;
        switch (b) {
            case 0:
                LanguageSelectActivity languageSelectActivity = (LanguageSelectActivity) eVar;
                int i5 = xa9Var.f;
                View view = xa9Var.a;
                if (i5 == 0) {
                    if (!z3) {
                        i4 -= languageSelectActivity.r;
                    }
                    wob wobVar = (wob) view;
                    wobVar.c();
                    if (!z3) {
                        if (!languageSelectActivity.h.isEmpty() && i4 >= 0 && i4 < languageSelectActivity.h.size()) {
                            ld6Var = (ld6) languageSelectActivity.h.get(i4);
                            break;
                        } else {
                            if (!languageSelectActivity.h.isEmpty()) {
                                i4 = ht2.k(1, i4, languageSelectActivity.h);
                            }
                            ld6Var = (i4 < 0 || i4 >= languageSelectActivity.f.size()) ? null : (ld6) languageSelectActivity.f.get(i4);
                            break;
                        }
                    } else {
                        ld6Var = (i4 < 0 || i4 >= languageSelectActivity.e.size()) ? null : (ld6) languageSelectActivity.e.get(i4);
                        break;
                    }
                    if (ld6Var != null) {
                        boolean h = ld6Var.h();
                        String str = ld6Var.a;
                        if (h) {
                            wobVar.b(String.format("%1$s (%2$s)", str, nd6.M0(2131748773, null)), ld6Var.b, !z);
                        } else {
                            wobVar.b(str, ld6Var.b, !z);
                        }
                    }
                    wobVar.setChecked(ld6Var == nd6.D0().B);
                    break;
                } else {
                    if (i5 == 2) {
                        xnb xnbVar = (xnb) view;
                        View view2 = xnbVar.e;
                        TextView textView = xnbVar.d;
                        TextView textView2 = xnbVar.c;
                        boolean z4 = xnbVar.I;
                        boolean z5 = nd6.a0;
                        if (z4 != z5) {
                            xnbVar.I = z5;
                            textView2.setGravity((z5 ? 5 : 3) | 16);
                            xnbVar.removeView(textView2);
                            boolean z6 = nd6.a0;
                            xnbVar.addView(textView2, dve.d(-1, -1.0f, (z6 ? 5 : 3) | 48, z6 ? 70.0f : xnbVar.F, 0.0f, z6 ? xnbVar.F : 70.0f, 0.0f));
                            textView.setGravity(nd6.a0 ? 5 : 3);
                            xnbVar.removeView(textView);
                            boolean z7 = nd6.a0;
                            xnbVar.addView(textView, dve.d(-2, -2.0f, (z7 ? 5 : 3) | 48, z7 ? 64.0f : xnbVar.F, 36.0f, z7 ? xnbVar.F : 64.0f, 0.0f));
                            xnbVar.removeView(view2);
                            xnbVar.addView(view2, dve.d(37, 20.0f, (nd6.a0 ? 3 : 5) | 16, 22.0f, 0.0f, 22.0f, 0.0f));
                        }
                        i2 = languageSelectActivity.manualTranslationPosition;
                        if (i4 != i2) {
                            i3 = languageSelectActivity.autoTranslationPosition;
                            if (i4 == i3) {
                                CharSequence M0 = nd6.M0(2131745022, null);
                                boolean f0 = languageSelectActivity.f0();
                                if (!languageSelectActivity.g0() && !languageSelectActivity.f0()) {
                                    r6 = false;
                                }
                                xnbVar.f(M0, f0, r6);
                                xnbVar.setCheckBoxIcon(languageSelectActivity.getUserConfig().p() ? 0 : R.drawable.permission_locked);
                                break;
                            }
                        } else {
                            xnbVar.f(nd6.M0(2131745023, null), languageSelectActivity.g0(), true);
                            xnbVar.setCheckBoxIcon(0);
                            break;
                        }
                    } else if (i5 == 3) {
                        ((fh5) view).setText(nd6.M0((i4 == 0 && (languageSelectActivity.getMessagesController().O2() || languageSelectActivity.getMessagesController().N2())) ? 2131743578 : 2131748776, null));
                        break;
                    } else if (i5 == 4) {
                        rpb rpbVar = (rpb) view;
                        rpbVar.d();
                        HashSet c0 = yg9.c0();
                        String M02 = nd6.M0(2131751291, null);
                        try {
                            boolean[] zArr = new boolean[1];
                            if (c0.size() != 0) {
                                if (c0.size() != 1) {
                                    Iterator it = c0.iterator();
                                    StringBuilder sb2 = new StringBuilder();
                                    Object[] objArr = true;
                                    while (it.hasNext()) {
                                        String str2 = (String) it.next();
                                        if (objArr == false) {
                                            sb2.append(", ");
                                        }
                                        String F0 = s6c.F0(s6c.K0(str2, zArr, null));
                                        if (F0 != null) {
                                            sb2.append(F0);
                                            objArr = false;
                                        }
                                    }
                                    sb = sb2.toString();
                                    try {
                                        float measureText = rpbVar.getValueTextView().getPaint().measureText(sb);
                                        Point point = hm.q;
                                        break;
                                    } catch (Exception unused) {
                                        break;
                                    }
                                } else {
                                    charSequence = s6c.F0(s6c.K0((String) c0.iterator().next(), zArr, null));
                                }
                            } else {
                                charSequence = "";
                            }
                        } catch (Exception unused2) {
                        }
                        if (charSequence == null) {
                            charSequence = String.format(nd6.J0(c0.size(), "Languages"), Integer.valueOf(c0.size()));
                        }
                        rpbVar.c(M02, charSequence, true, false);
                        break;
                    } else if (i5 == 5) {
                        ((rpb) view).d();
                        break;
                    } else if (i5 == 6) {
                        job jobVar = (job) view;
                        tf1 tf1Var = jobVar.a;
                        boolean z8 = jobVar.n;
                        boolean z9 = nd6.a0;
                        if (z8 != z9) {
                            jobVar.n = z9;
                            tf1Var.setGravity(z9 ? 5 : 3);
                            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) tf1Var.getLayoutParams();
                            layoutParams.gravity = (nd6.a0 ? 5 : 3) | 48;
                            tf1Var.setLayoutParams(layoutParams);
                        }
                        if (i4 != languageSelectActivity.n) {
                            jobVar.setTopPadding(0);
                            jobVar.setBottomPadding(16);
                            break;
                        } else {
                            jobVar.setText(nd6.M0(2131743577, null));
                            jobVar.setTopPadding(11);
                            jobVar.setBottomPadding(16);
                            break;
                        }
                    }
                }
                break;
            default:
                yg9 yg9Var = (yg9) eVar;
                int i6 = xa9Var.f;
                View view3 = xa9Var.a;
                if (i6 == 0) {
                    ynb ynbVar = (ynb) view3;
                    if (z3) {
                        if (i4 >= 0 && i4 < yg9Var.f.size()) {
                            u7cVar = (u7c) yg9Var.f.get(i4);
                        }
                        break;
                    } else {
                        int i7 = yg9Var.e;
                        if (i7 >= 0 && i4 > i7) {
                            i4--;
                        }
                        if (i4 >= 0 && i4 < yg9Var.h.size()) {
                            u7cVar = (u7c) yg9Var.h.get(i4);
                            break;
                        }
                        z2 = false;
                    }
                    if (u7cVar != null) {
                        String str3 = u7cVar.c;
                        if (str3 == null) {
                            str3 = u7cVar.b;
                        }
                        ynbVar.b(str3, u7cVar.b, false, !z2);
                        ynbVar.setChecked(yg9Var.r.contains(u7cVar.a));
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
        rpbVar.c(M02, charSequence, true, false);
    }

    @Override // aa9
    public final xa9 x(ViewGroup viewGroup, int i) {
        View view;
        View view2;
        byte b = this.c;
        Context context = this.d;
        switch (b) {
            case 0:
                if (i != 0) {
                    view = i != 2 ? i != 3 ? (i == 4 || i == 5) ? new rpb(context) : i != 6 ? new kfa(context, (mk9) null) : new job(context) : new fh5(context) : new xnb(context);
                } else {
                    wob wobVar = new wob(context);
                    wobVar.e = 50;
                    wobVar.n = (byte) 21;
                    TextView textView = new TextView(context);
                    wobVar.a = textView;
                    asb.X(textView, brb.G6, null);
                    um8.w(textView, 1, 16.0f, 1, 1);
                    textView.setSingleLine(true);
                    textView.setGravity((nd6.a0 ? 5 : 3) | 16);
                    TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
                    textView.setEllipsize(truncateAt);
                    boolean z = nd6.a0;
                    wobVar.addView(textView, dve.d(-1, -1.0f, (z ? 5 : 3) | 48, z ? 21.0f : 64.0f, 0.0f, z ? 64.0f : 21.0f, 0.0f));
                    TextView textView2 = new TextView(context);
                    wobVar.b = textView2;
                    asb.X(textView2, brb.z6, null);
                    textView2.setTextSize(1, 13.0f);
                    textView2.setGravity(nd6.a0 ? 5 : 3);
                    textView2.setLines(1);
                    textView2.setMaxLines(1);
                    textView2.setSingleLine(true);
                    textView2.setPadding(0, 0, 0, 0);
                    textView2.setEllipsize(truncateAt);
                    boolean z2 = nd6.a0;
                    wobVar.addView(textView2, dve.d(-2, -2.0f, (z2 ? 5 : 3) | 48, z2 ? 21.0f : 64.0f, 36.0f, z2 ? 64.0f : 21.0f, 0.0f));
                    RadioButton radioButton = new RadioButton(context);
                    wobVar.c = radioButton;
                    radioButton.setSize(hm.L(20.0f));
                    asb.O(radioButton, brb.g7, brb.h7, null);
                    wobVar.addView(radioButton, dve.d(20, 20.0f, (nd6.a0 ? 5 : 3) | 16, 22.0f, 0.0f, 22.0f, 0.0f));
                    wobVar.h = nd6.a0;
                    wobVar.setClipChildren(false);
                    view = wobVar;
                }
                return new e99(view);
            default:
                if (i == 0) {
                    view2 = new ynb(context);
                } else if (i != 2) {
                    view2 = new kfa(context, (mk9) null);
                } else {
                    fh5 fh5Var = new fh5(context);
                    fh5Var.setText(nd6.M0(2131752057, null));
                    view2 = fh5Var;
                }
                return new e99(view2);
        }
    }

    @Override // aa9
    public final void y(xa9 xa9Var) {
        switch (this.c) {
            case 0:
                View view = xa9Var.a;
                if (view instanceof wob) {
                    ((wob) view).c();
                    break;
                }
                break;
        }
    }
}
