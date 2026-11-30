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

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class p06 extends k99 {
    public final /* synthetic */ byte c;
    public final Context d;
    public final boolean e;
    public final /* synthetic */ e f;

    public /* synthetic */ p06(e eVar, Context context, boolean z, byte b) {
        this.c = b;
        this.f = eVar;
        this.d = context;
        this.e = z;
    }

    @Override // k99
    public final boolean D(na9 na9Var) {
        switch (this.c) {
            case 0:
                int i = na9Var.f;
                if (i == 0 || i == 4 || i == 5 || i == 2) {
                    break;
                }
                break;
            default:
                if (na9Var.f == 0) {
                    break;
                }
                break;
        }
        return true;
    }

    @Override // r99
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
                    if (languageSelectActivity.getMessagesController().M2() && !languageSelectActivity.getMessagesController().M3()) {
                        i2++;
                    }
                    if (languageSelectActivity.d0() || languageSelectActivity.e0()) {
                        i2++;
                    }
                    i = i2 + 1;
                } else {
                    i = 1;
                }
                int size = languageSelectActivity.f.size() + i + 1;
                return !languageSelectActivity.h.isEmpty() ? size + languageSelectActivity.h.size() + 1 : size;
            default:
                og9 og9Var = (og9) eVar;
                if (!z) {
                    return og9Var.h.size() + (og9Var.e < 0 ? 0 : 1);
                }
                ArrayList arrayList2 = og9Var.f;
                if (arrayList2 != null) {
                    return arrayList2.size();
                }
                return 0;
        }
    }

    @Override // r99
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
                            if (!languageSelectActivity.getMessagesController().M2() || languageSelectActivity.getMessagesController().M3()) {
                                languageSelectActivity.autoTranslationPosition = -1;
                            } else {
                                int i5 = i3 - 1;
                                if (i3 == 0) {
                                    languageSelectActivity.autoTranslationPosition = i;
                                } else {
                                    i3 = i5;
                                }
                            }
                            if (languageSelectActivity.d0() || languageSelectActivity.e0()) {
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
                if (z || i != ((og9) eVar).e) {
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
    
        if (r4 <= java.lang.Math.min((r8.x - gl.M(34.0f)) / 2.0f, (r8.x - gl.M(84.0f)) - r1.getTextView().getPaint().measureText(r2))) goto L79;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:71:0x0189  */
    @Override // r99
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void t(na9 na9Var, int i) {
        qc6 qc6Var;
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
        k7c k7cVar = null;
        charSequence = null;
        e eVar = this.f;
        switch (b) {
            case 0:
                LanguageSelectActivity languageSelectActivity = (LanguageSelectActivity) eVar;
                int i5 = na9Var.f;
                View view = na9Var.a;
                if (i5 == 0) {
                    if (!z3) {
                        i4 -= languageSelectActivity.r;
                    }
                    kob kobVar = (kob) view;
                    kobVar.c();
                    if (!z3) {
                        if (!languageSelectActivity.h.isEmpty() && i4 >= 0 && i4 < languageSelectActivity.h.size()) {
                            qc6Var = (qc6) languageSelectActivity.h.get(i4);
                            break;
                        } else {
                            if (!languageSelectActivity.h.isEmpty()) {
                                i4 = ks2.k(1, i4, languageSelectActivity.h);
                            }
                            qc6Var = (i4 < 0 || i4 >= languageSelectActivity.f.size()) ? null : (qc6) languageSelectActivity.f.get(i4);
                            break;
                        }
                    } else {
                        qc6Var = (i4 < 0 || i4 >= languageSelectActivity.e.size()) ? null : (qc6) languageSelectActivity.e.get(i4);
                        break;
                    }
                    if (qc6Var != null) {
                        boolean h = qc6Var.h();
                        String str = qc6Var.a;
                        if (h) {
                            kobVar.b(String.format("%1$s (%2$s)", str, sc6.M0(2131748797, null)), qc6Var.b, !z);
                        } else {
                            kobVar.b(str, qc6Var.b, !z);
                        }
                    }
                    kobVar.setChecked(qc6Var == sc6.D0().B);
                    break;
                } else {
                    if (i5 == 2) {
                        lnb lnbVar = (lnb) view;
                        View view2 = lnbVar.e;
                        TextView textView = lnbVar.d;
                        TextView textView2 = lnbVar.c;
                        boolean z4 = lnbVar.I;
                        boolean z5 = sc6.a0;
                        if (z4 != z5) {
                            lnbVar.I = z5;
                            textView2.setGravity((z5 ? 5 : 3) | 16);
                            lnbVar.removeView(textView2);
                            boolean z6 = sc6.a0;
                            lnbVar.addView(textView2, que.d(-1, -1.0f, (z6 ? 5 : 3) | 48, z6 ? 70.0f : lnbVar.F, 0.0f, z6 ? lnbVar.F : 70.0f, 0.0f));
                            textView.setGravity(sc6.a0 ? 5 : 3);
                            lnbVar.removeView(textView);
                            boolean z7 = sc6.a0;
                            lnbVar.addView(textView, que.d(-2, -2.0f, (z7 ? 5 : 3) | 48, z7 ? 64.0f : lnbVar.F, 36.0f, z7 ? lnbVar.F : 64.0f, 0.0f));
                            lnbVar.removeView(view2);
                            lnbVar.addView(view2, que.d(37, 20.0f, (sc6.a0 ? 3 : 5) | 16, 22.0f, 0.0f, 22.0f, 0.0f));
                        }
                        i2 = languageSelectActivity.manualTranslationPosition;
                        if (i4 != i2) {
                            i3 = languageSelectActivity.autoTranslationPosition;
                            if (i4 == i3) {
                                CharSequence M0 = sc6.M0(2131745046, null);
                                boolean d0 = languageSelectActivity.d0();
                                if (!languageSelectActivity.e0() && !languageSelectActivity.d0()) {
                                    r6 = false;
                                }
                                lnbVar.f(M0, d0, r6);
                                lnbVar.setCheckBoxIcon(languageSelectActivity.getUserConfig().p() ? 0 : R.drawable.permission_locked);
                                break;
                            }
                        } else {
                            lnbVar.f(sc6.M0(2131745047, null), languageSelectActivity.e0(), true);
                            lnbVar.setCheckBoxIcon(0);
                            break;
                        }
                    } else if (i5 == 3) {
                        ((kg5) view).setText(sc6.M0((i4 == 0 && (languageSelectActivity.getMessagesController().N2() || languageSelectActivity.getMessagesController().M2())) ? 2131743602 : 2131748800, null));
                        break;
                    } else if (i5 == 4) {
                        gpb gpbVar = (gpb) view;
                        gpbVar.d();
                        HashSet a0 = og9.a0();
                        String M02 = sc6.M0(2131751315, null);
                        try {
                            boolean[] zArr = new boolean[1];
                            if (a0.size() != 0) {
                                if (a0.size() != 1) {
                                    Iterator it = a0.iterator();
                                    StringBuilder sb2 = new StringBuilder();
                                    Object[] objArr = true;
                                    while (it.hasNext()) {
                                        String str2 = (String) it.next();
                                        if (objArr == false) {
                                            sb2.append(", ");
                                        }
                                        String F0 = i6c.F0(i6c.K0(str2, zArr, null));
                                        if (F0 != null) {
                                            sb2.append(F0);
                                            objArr = false;
                                        }
                                    }
                                    sb = sb2.toString();
                                    try {
                                        float measureText = gpbVar.getValueTextView().getPaint().measureText(sb);
                                        Point point = gl.q;
                                        break;
                                    } catch (Exception unused) {
                                        break;
                                    }
                                } else {
                                    charSequence = i6c.F0(i6c.K0((String) a0.iterator().next(), zArr, null));
                                }
                            } else {
                                charSequence = "";
                            }
                        } catch (Exception unused2) {
                        }
                        if (charSequence == null) {
                            charSequence = String.format(sc6.J0(a0.size(), "Languages"), Integer.valueOf(a0.size()));
                        }
                        gpbVar.c(M02, charSequence, true, false);
                        break;
                    } else if (i5 == 5) {
                        ((gpb) view).d();
                        break;
                    } else if (i5 == 6) {
                        xnb xnbVar = (xnb) view;
                        ve1 ve1Var = xnbVar.a;
                        boolean z8 = xnbVar.n;
                        boolean z9 = sc6.a0;
                        if (z8 != z9) {
                            xnbVar.n = z9;
                            ve1Var.setGravity(z9 ? 5 : 3);
                            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) ve1Var.getLayoutParams();
                            layoutParams.gravity = (sc6.a0 ? 5 : 3) | 48;
                            ve1Var.setLayoutParams(layoutParams);
                        }
                        if (i4 != languageSelectActivity.n) {
                            xnbVar.setTopPadding(0);
                            xnbVar.setBottomPadding(16);
                            break;
                        } else {
                            xnbVar.setText(sc6.M0(2131743601, null));
                            xnbVar.setTopPadding(11);
                            xnbVar.setBottomPadding(16);
                            break;
                        }
                    }
                }
                break;
            default:
                og9 og9Var = (og9) eVar;
                int i6 = na9Var.f;
                View view3 = na9Var.a;
                if (i6 == 0) {
                    mnb mnbVar = (mnb) view3;
                    if (z3) {
                        if (i4 >= 0 && i4 < og9Var.f.size()) {
                            k7cVar = (k7c) og9Var.f.get(i4);
                        }
                        break;
                    } else {
                        int i7 = og9Var.e;
                        if (i7 >= 0 && i4 > i7) {
                            i4--;
                        }
                        if (i4 >= 0 && i4 < og9Var.h.size()) {
                            k7cVar = (k7c) og9Var.h.get(i4);
                            break;
                        }
                        z2 = false;
                    }
                    if (k7cVar != null) {
                        String str3 = k7cVar.c;
                        if (str3 == null) {
                            str3 = k7cVar.b;
                        }
                        mnbVar.b(str3, k7cVar.b, false, !z2);
                        mnbVar.setChecked(og9Var.r.contains(k7cVar.a));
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
        gpbVar.c(M02, charSequence, true, false);
    }

    @Override // r99
    public final na9 x(ViewGroup viewGroup, int i) {
        View view;
        View view2;
        byte b = this.c;
        Context context = this.d;
        switch (b) {
            case 0:
                if (i != 0) {
                    view = i != 2 ? i != 3 ? (i == 4 || i == 5) ? new gpb(context) : i != 6 ? new efa(context, (ck9) null) : new xnb(context) : new kg5(context) : new lnb(context);
                } else {
                    kob kobVar = new kob(context);
                    kobVar.e = 50;
                    kobVar.n = (byte) 21;
                    TextView textView = new TextView(context);
                    kobVar.a = textView;
                    nrb.X(textView, pqb.G6, null);
                    km8.w(textView, 1, 16.0f, 1, 1);
                    textView.setSingleLine(true);
                    textView.setGravity((sc6.a0 ? 5 : 3) | 16);
                    TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
                    textView.setEllipsize(truncateAt);
                    boolean z = sc6.a0;
                    kobVar.addView(textView, que.d(-1, -1.0f, (z ? 5 : 3) | 48, z ? 21.0f : 64.0f, 0.0f, z ? 64.0f : 21.0f, 0.0f));
                    TextView textView2 = new TextView(context);
                    kobVar.b = textView2;
                    nrb.X(textView2, pqb.z6, null);
                    textView2.setTextSize(1, 13.0f);
                    textView2.setGravity(sc6.a0 ? 5 : 3);
                    textView2.setLines(1);
                    textView2.setMaxLines(1);
                    textView2.setSingleLine(true);
                    textView2.setPadding(0, 0, 0, 0);
                    textView2.setEllipsize(truncateAt);
                    boolean z2 = sc6.a0;
                    kobVar.addView(textView2, que.d(-2, -2.0f, (z2 ? 5 : 3) | 48, z2 ? 21.0f : 64.0f, 36.0f, z2 ? 64.0f : 21.0f, 0.0f));
                    RadioButton radioButton = new RadioButton(context);
                    kobVar.c = radioButton;
                    radioButton.setSize(gl.M(20.0f));
                    nrb.O(radioButton, pqb.g7, pqb.h7, null);
                    kobVar.addView(radioButton, que.d(20, 20.0f, (sc6.a0 ? 5 : 3) | 16, 22.0f, 0.0f, 22.0f, 0.0f));
                    kobVar.h = sc6.a0;
                    kobVar.setClipChildren(false);
                    view = kobVar;
                }
                return new v89(view);
            default:
                if (i == 0) {
                    view2 = new mnb(context);
                } else if (i != 2) {
                    view2 = new efa(context, (ck9) null);
                } else {
                    kg5 kg5Var = new kg5(context);
                    kg5Var.setText(sc6.M0(2131752081, null));
                    view2 = kg5Var;
                }
                return new v89(view2);
        }
    }

    @Override // r99
    public final void y(na9 na9Var) {
        switch (this.c) {
            case 0:
                View view = na9Var.a;
                if (view instanceof kob) {
                    ((kob) view).c();
                    break;
                }
                break;
        }
    }
}
