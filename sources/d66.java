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

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class d66 extends fg9 {
    public final /* synthetic */ byte c;
    public final Context d;
    public final boolean e;
    public final /* synthetic */ e f;

    public /* synthetic */ d66(e eVar, Context context, boolean z, byte b) {
        this.c = b;
        this.f = eVar;
        this.d = context;
        this.e = z;
    }

    @Override // fg9
    public final boolean D(hh9 hh9Var) {
        switch (this.c) {
            case 0:
                int i = hh9Var.f;
                if (i == 0 || i == 4 || i == 5 || i == 2) {
                    break;
                }
                break;
            default:
                if (hh9Var.f == 0) {
                    break;
                }
                break;
        }
        return true;
    }

    @Override // lg9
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
                if (languageSelectActivity.getMessagesController().N2() || languageSelectActivity.getMessagesController().M2()) {
                    int i2 = languageSelectActivity.getMessagesController().N2() ? 3 : 2;
                    if (languageSelectActivity.getMessagesController().M2() && !languageSelectActivity.getMessagesController().N3()) {
                        i2++;
                    }
                    if (languageSelectActivity.g0() || languageSelectActivity.h0()) {
                        i2++;
                    }
                    i = i2 + 1;
                } else {
                    i = 1;
                }
                int size = languageSelectActivity.f.size() + i + 1;
                return !languageSelectActivity.h.isEmpty() ? size + languageSelectActivity.h.size() + 1 : size;
            default:
                bn9 bn9Var = (bn9) eVar;
                if (!z) {
                    return bn9Var.h.size() + (bn9Var.e < 0 ? 0 : 1);
                }
                ArrayList arrayList2 = bn9Var.f;
                if (arrayList2 != null) {
                    return arrayList2.size();
                }
                return 0;
        }
    }

    @Override // lg9
    public final int d(int i) {
        int i2;
        byte b = this.c;
        e eVar = this.f;
        boolean z = this.e;
        switch (b) {
            case 0:
                LanguageSelectActivity languageSelectActivity = (LanguageSelectActivity) eVar;
                if (!z) {
                    if (languageSelectActivity.getMessagesController().N2() || languageSelectActivity.getMessagesController().M2()) {
                        int i3 = i - 1;
                        if (i != 0) {
                            if (languageSelectActivity.getMessagesController().N2()) {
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
                            if (!languageSelectActivity.getMessagesController().M2() || languageSelectActivity.getMessagesController().N3()) {
                                languageSelectActivity.autoTranslationPosition = -1;
                            } else {
                                int i5 = i3 - 1;
                                if (i3 == 0) {
                                    languageSelectActivity.autoTranslationPosition = i;
                                } else {
                                    i3 = i5;
                                }
                            }
                            if (languageSelectActivity.g0() || languageSelectActivity.h0()) {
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
                if (z || i != ((bn9) eVar).e) {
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
    
        if (r4 <= java.lang.Math.min((r8.x - bm.M(34.0f)) / 2.0f, (r8.x - bm.M(84.0f)) - r1.getTextView().getPaint().measureText(r2))) goto L79;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:71:0x0189  */
    @Override // lg9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void t(hh9 hh9Var, int i) {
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
        dfc dfcVar = null;
        charSequence = null;
        e eVar = this.f;
        switch (b) {
            case 0:
                LanguageSelectActivity languageSelectActivity = (LanguageSelectActivity) eVar;
                int i5 = hh9Var.f;
                View view = hh9Var.a;
                if (i5 == 0) {
                    if (!z3) {
                        i4 -= languageSelectActivity.r;
                    }
                    dwb dwbVar = (dwb) view;
                    dwbVar.c();
                    if (!z3) {
                        if (!languageSelectActivity.h.isEmpty() && i4 >= 0 && i4 < languageSelectActivity.h.size()) {
                            hi6Var = (hi6) languageSelectActivity.h.get(i4);
                            break;
                        } else {
                            if (!languageSelectActivity.h.isEmpty()) {
                                i4 = zu2.i(1, i4, languageSelectActivity.h);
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
                            dwbVar.b(String.format("%1$s (%2$s)", str, ki6.M0(2131748772, null)), hi6Var.b, !z);
                        } else {
                            dwbVar.b(str, hi6Var.b, !z);
                        }
                    }
                    dwbVar.setChecked(hi6Var == ki6.D0().B);
                    break;
                } else {
                    if (i5 == 2) {
                        evb evbVar = (evb) view;
                        View view2 = evbVar.e;
                        TextView textView = evbVar.d;
                        TextView textView2 = evbVar.c;
                        boolean z4 = evbVar.I;
                        boolean z5 = ki6.a0;
                        if (z4 != z5) {
                            evbVar.I = z5;
                            textView2.setGravity((z5 ? 5 : 3) | 16);
                            evbVar.removeView(textView2);
                            boolean z6 = ki6.a0;
                            evbVar.addView(textView2, l3f.d(-1, -1.0f, (z6 ? 5 : 3) | 48, z6 ? 70.0f : evbVar.F, 0.0f, z6 ? evbVar.F : 70.0f, 0.0f));
                            textView.setGravity(ki6.a0 ? 5 : 3);
                            evbVar.removeView(textView);
                            boolean z7 = ki6.a0;
                            evbVar.addView(textView, l3f.d(-2, -2.0f, (z7 ? 5 : 3) | 48, z7 ? 64.0f : evbVar.F, 36.0f, z7 ? evbVar.F : 64.0f, 0.0f));
                            evbVar.removeView(view2);
                            evbVar.addView(view2, l3f.d(37, 20.0f, (ki6.a0 ? 3 : 5) | 16, 22.0f, 0.0f, 22.0f, 0.0f));
                        }
                        i2 = languageSelectActivity.manualTranslationPosition;
                        if (i4 != i2) {
                            i3 = languageSelectActivity.autoTranslationPosition;
                            if (i4 == i3) {
                                CharSequence M0 = ki6.M0(2131744960, null);
                                boolean g0 = languageSelectActivity.g0();
                                if (!languageSelectActivity.h0() && !languageSelectActivity.g0()) {
                                    r6 = false;
                                }
                                evbVar.f(M0, g0, r6);
                                evbVar.setCheckBoxIcon(languageSelectActivity.getUserConfig().p() ? 0 : R.drawable.permission_locked);
                                break;
                            }
                        } else {
                            evbVar.f(ki6.M0(2131744961, null), languageSelectActivity.h0(), true);
                            evbVar.setCheckBoxIcon(0);
                            break;
                        }
                    } else if (i5 == 3) {
                        ((yl5) view).setText(ki6.M0((i4 == 0 && (languageSelectActivity.getMessagesController().N2() || languageSelectActivity.getMessagesController().M2())) ? 2131743513 : 2131748775, null));
                        break;
                    } else if (i5 == 4) {
                        ywb ywbVar = (ywb) view;
                        ywbVar.d();
                        HashSet d0 = bn9.d0();
                        String M02 = ki6.M0(2131751317, null);
                        try {
                            boolean[] zArr = new boolean[1];
                            if (d0.size() != 0) {
                                if (d0.size() != 1) {
                                    Iterator it = d0.iterator();
                                    StringBuilder sb2 = new StringBuilder();
                                    Object[] objArr = true;
                                    while (it.hasNext()) {
                                        String str2 = (String) it.next();
                                        if (objArr == false) {
                                            sb2.append(", ");
                                        }
                                        String A0 = bec.A0(bec.F0(str2, zArr, null, false));
                                        if (A0 != null) {
                                            sb2.append(A0);
                                            objArr = false;
                                        }
                                    }
                                    sb = sb2.toString();
                                    try {
                                        float measureText = ywbVar.getValueTextView().getPaint().measureText(sb);
                                        Point point = bm.q;
                                        break;
                                    } catch (Exception unused) {
                                        break;
                                    }
                                } else {
                                    charSequence = bec.A0(bec.F0((String) d0.iterator().next(), zArr, null, false));
                                }
                            } else {
                                charSequence = "";
                            }
                        } catch (Exception unused2) {
                        }
                        if (charSequence == null) {
                            charSequence = String.format(ki6.J0(d0.size(), "Languages"), Integer.valueOf(d0.size()));
                        }
                        ywbVar.c(M02, charSequence, true, false);
                        break;
                    } else if (i5 == 5) {
                        ((ywb) view).d();
                        break;
                    } else if (i5 == 6) {
                        qvb qvbVar = (qvb) view;
                        gg1 gg1Var = qvbVar.a;
                        boolean z8 = qvbVar.n;
                        boolean z9 = ki6.a0;
                        if (z8 != z9) {
                            qvbVar.n = z9;
                            gg1Var.setGravity(z9 ? 5 : 3);
                            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) gg1Var.getLayoutParams();
                            layoutParams.gravity = (ki6.a0 ? 5 : 3) | 48;
                            gg1Var.setLayoutParams(layoutParams);
                        }
                        if (i4 != languageSelectActivity.n) {
                            qvbVar.setTopPadding(0);
                            qvbVar.setBottomPadding(16);
                            break;
                        } else {
                            qvbVar.setText(ki6.M0(2131743512, null));
                            qvbVar.setTopPadding(11);
                            qvbVar.setBottomPadding(16);
                            break;
                        }
                    }
                }
                break;
            default:
                bn9 bn9Var = (bn9) eVar;
                int i6 = hh9Var.f;
                View view3 = hh9Var.a;
                if (i6 == 0) {
                    fvb fvbVar = (fvb) view3;
                    if (z3) {
                        if (i4 >= 0 && i4 < bn9Var.f.size()) {
                            dfcVar = (dfc) bn9Var.f.get(i4);
                        }
                        break;
                    } else {
                        int i7 = bn9Var.e;
                        if (i7 >= 0 && i4 > i7) {
                            i4--;
                        }
                        if (i4 >= 0 && i4 < bn9Var.h.size()) {
                            dfcVar = (dfc) bn9Var.h.get(i4);
                            break;
                        }
                        z2 = false;
                    }
                    if (dfcVar != null) {
                        String str3 = dfcVar.c;
                        if (str3 == null) {
                            str3 = dfcVar.b;
                        }
                        fvbVar.b(str3, dfcVar.b, false, !z2);
                        fvbVar.setChecked(bn9Var.r.contains(dfcVar.a));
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
        ywbVar.c(M02, charSequence, true, false);
    }

    @Override // lg9
    public final hh9 x(ViewGroup viewGroup, int i) {
        View view;
        View view2;
        byte b = this.c;
        Context context = this.d;
        switch (b) {
            case 0:
                if (i != 0) {
                    view = i != 2 ? i != 3 ? (i == 4 || i == 5) ? new ywb(context) : i != 6 ? new cma(context, (ss9) null) : new qvb(context) : new yl5(context) : new evb(context);
                } else {
                    dwb dwbVar = new dwb(context);
                    dwbVar.e = 50;
                    dwbVar.n = (byte) 21;
                    TextView textView = new TextView(context);
                    dwbVar.a = textView;
                    izb.X(textView, gyb.A6, null);
                    ft8.x(textView, 1, 16.0f, 1, 1);
                    textView.setSingleLine(true);
                    textView.setGravity((ki6.a0 ? 5 : 3) | 16);
                    TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
                    textView.setEllipsize(truncateAt);
                    boolean z = ki6.a0;
                    dwbVar.addView(textView, l3f.d(-1, -1.0f, (z ? 5 : 3) | 48, z ? 21.0f : 64.0f, 0.0f, z ? 64.0f : 21.0f, 0.0f));
                    TextView textView2 = new TextView(context);
                    dwbVar.b = textView2;
                    izb.X(textView2, gyb.t6, null);
                    textView2.setTextSize(1, 13.0f);
                    textView2.setGravity(ki6.a0 ? 5 : 3);
                    textView2.setLines(1);
                    textView2.setMaxLines(1);
                    textView2.setSingleLine(true);
                    textView2.setPadding(0, 0, 0, 0);
                    textView2.setEllipsize(truncateAt);
                    boolean z2 = ki6.a0;
                    dwbVar.addView(textView2, l3f.d(-2, -2.0f, (z2 ? 5 : 3) | 48, z2 ? 21.0f : 64.0f, 36.0f, z2 ? 64.0f : 21.0f, 0.0f));
                    RadioButton radioButton = new RadioButton(context);
                    dwbVar.c = radioButton;
                    radioButton.setSize(bm.M(20.0f));
                    izb.O(radioButton, gyb.a7, gyb.b7, null);
                    dwbVar.addView(radioButton, l3f.d(20, 20.0f, (ki6.a0 ? 5 : 3) | 16, 22.0f, 0.0f, 22.0f, 0.0f));
                    dwbVar.h = ki6.a0;
                    dwbVar.setClipChildren(false);
                    view = dwbVar;
                }
                return new qf9(view);
            default:
                if (i == 0) {
                    view2 = new fvb(context);
                } else if (i != 2) {
                    view2 = new cma(context, (ss9) null);
                } else {
                    yl5 yl5Var = new yl5(context);
                    yl5Var.setText(ki6.M0(2131752083, null));
                    view2 = yl5Var;
                }
                return new qf9(view2);
        }
    }

    @Override // lg9
    public final void y(hh9 hh9Var) {
        switch (this.c) {
            case 0:
                View view = hh9Var.a;
                if (view instanceof dwb) {
                    ((dwb) view).c();
                    break;
                }
                break;
        }
    }
}
