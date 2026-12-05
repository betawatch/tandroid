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

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class u36 extends sd9 {
    public final /* synthetic */ byte c;
    public final Context d;
    public final boolean e;
    public final /* synthetic */ e f;

    public /* synthetic */ u36(e eVar, Context context, boolean z, byte b) {
        this.c = b;
        this.f = eVar;
        this.d = context;
        this.e = z;
    }

    @Override // sd9
    public final boolean D(ue9 ue9Var) {
        switch (this.c) {
            case 0:
                int i = ue9Var.f;
                if (i == 0 || i == 4 || i == 5 || i == 2) {
                    break;
                }
                break;
            default:
                if (ue9Var.f == 0) {
                    break;
                }
                break;
        }
        return true;
    }

    @Override // yd9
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
                vk9 vk9Var = (vk9) eVar;
                if (!z) {
                    return vk9Var.h.size() + (vk9Var.e < 0 ? 0 : 1);
                }
                ArrayList arrayList2 = vk9Var.f;
                if (arrayList2 != null) {
                    return arrayList2.size();
                }
                return 0;
        }
    }

    @Override // yd9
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
                if (z || i != ((vk9) eVar).e) {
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
    
        if (r4 <= java.lang.Math.min((r8.x - pl.M(34.0f)) / 2.0f, (r8.x - pl.M(84.0f)) - r1.getTextView().getPaint().measureText(r2))) goto L79;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:71:0x0189  */
    @Override // yd9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void t(ue9 ue9Var, int i) {
        xf6 xf6Var;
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
        fcc fccVar = null;
        charSequence = null;
        e eVar = this.f;
        switch (b) {
            case 0:
                LanguageSelectActivity languageSelectActivity = (LanguageSelectActivity) eVar;
                int i5 = ue9Var.f;
                View view = ue9Var.a;
                if (i5 == 0) {
                    if (!z3) {
                        i4 -= languageSelectActivity.r;
                    }
                    gtb gtbVar = (gtb) view;
                    gtbVar.c();
                    if (!z3) {
                        if (!languageSelectActivity.h.isEmpty() && i4 >= 0 && i4 < languageSelectActivity.h.size()) {
                            xf6Var = (xf6) languageSelectActivity.h.get(i4);
                            break;
                        } else {
                            if (!languageSelectActivity.h.isEmpty()) {
                                i4 = zt2.k(1, i4, languageSelectActivity.h);
                            }
                            xf6Var = (i4 < 0 || i4 >= languageSelectActivity.f.size()) ? null : (xf6) languageSelectActivity.f.get(i4);
                            break;
                        }
                    } else {
                        xf6Var = (i4 < 0 || i4 >= languageSelectActivity.e.size()) ? null : (xf6) languageSelectActivity.e.get(i4);
                        break;
                    }
                    if (xf6Var != null) {
                        boolean h = xf6Var.h();
                        String str = xf6Var.a;
                        if (h) {
                            gtbVar.b(String.format("%1$s (%2$s)", str, ag6.M0(2131748797, null)), xf6Var.b, !z);
                        } else {
                            gtbVar.b(str, xf6Var.b, !z);
                        }
                    }
                    gtbVar.setChecked(xf6Var == ag6.D0().B);
                    break;
                } else {
                    if (i5 == 2) {
                        hsb hsbVar = (hsb) view;
                        View view2 = hsbVar.e;
                        TextView textView = hsbVar.d;
                        TextView textView2 = hsbVar.c;
                        boolean z4 = hsbVar.I;
                        boolean z5 = ag6.a0;
                        if (z4 != z5) {
                            hsbVar.I = z5;
                            textView2.setGravity((z5 ? 5 : 3) | 16);
                            hsbVar.removeView(textView2);
                            boolean z6 = ag6.a0;
                            hsbVar.addView(textView2, j0f.d(-1, -1.0f, (z6 ? 5 : 3) | 48, z6 ? 70.0f : hsbVar.F, 0.0f, z6 ? hsbVar.F : 70.0f, 0.0f));
                            textView.setGravity(ag6.a0 ? 5 : 3);
                            hsbVar.removeView(textView);
                            boolean z7 = ag6.a0;
                            hsbVar.addView(textView, j0f.d(-2, -2.0f, (z7 ? 5 : 3) | 48, z7 ? 64.0f : hsbVar.F, 36.0f, z7 ? hsbVar.F : 64.0f, 0.0f));
                            hsbVar.removeView(view2);
                            hsbVar.addView(view2, j0f.d(37, 20.0f, (ag6.a0 ? 3 : 5) | 16, 22.0f, 0.0f, 22.0f, 0.0f));
                        }
                        i2 = languageSelectActivity.manualTranslationPosition;
                        if (i4 != i2) {
                            i3 = languageSelectActivity.autoTranslationPosition;
                            if (i4 == i3) {
                                CharSequence M0 = ag6.M0(2131744998, null);
                                boolean f0 = languageSelectActivity.f0();
                                if (!languageSelectActivity.g0() && !languageSelectActivity.f0()) {
                                    r6 = false;
                                }
                                hsbVar.f(M0, f0, r6);
                                hsbVar.setCheckBoxIcon(languageSelectActivity.getUserConfig().p() ? 0 : R.drawable.permission_locked);
                                break;
                            }
                        } else {
                            hsbVar.f(ag6.M0(2131744999, null), languageSelectActivity.g0(), true);
                            hsbVar.setCheckBoxIcon(0);
                            break;
                        }
                    } else if (i5 == 3) {
                        ((pj5) view).setText(ag6.M0((i4 == 0 && (languageSelectActivity.getMessagesController().N2() || languageSelectActivity.getMessagesController().M2())) ? 2131743551 : 2131748800, null));
                        break;
                    } else if (i5 == 4) {
                        bub bubVar = (bub) view;
                        bubVar.d();
                        HashSet c0 = vk9.c0();
                        String M02 = ag6.M0(2131751315, null);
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
                                        String A0 = dbc.A0(dbc.F0(str2, zArr, null));
                                        if (A0 != null) {
                                            sb2.append(A0);
                                            objArr = false;
                                        }
                                    }
                                    sb = sb2.toString();
                                    try {
                                        float measureText = bubVar.getValueTextView().getPaint().measureText(sb);
                                        Point point = pl.q;
                                        break;
                                    } catch (Exception unused) {
                                        break;
                                    }
                                } else {
                                    charSequence = dbc.A0(dbc.F0((String) c0.iterator().next(), zArr, null));
                                }
                            } else {
                                charSequence = "";
                            }
                        } catch (Exception unused2) {
                        }
                        if (charSequence == null) {
                            charSequence = String.format(ag6.J0(c0.size(), "Languages"), Integer.valueOf(c0.size()));
                        }
                        bubVar.c(M02, charSequence, true, false);
                        break;
                    } else if (i5 == 5) {
                        ((bub) view).d();
                        break;
                    } else if (i5 == 6) {
                        tsb tsbVar = (tsb) view;
                        uf1 uf1Var = tsbVar.a;
                        boolean z8 = tsbVar.n;
                        boolean z9 = ag6.a0;
                        if (z8 != z9) {
                            tsbVar.n = z9;
                            uf1Var.setGravity(z9 ? 5 : 3);
                            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) uf1Var.getLayoutParams();
                            layoutParams.gravity = (ag6.a0 ? 5 : 3) | 48;
                            uf1Var.setLayoutParams(layoutParams);
                        }
                        if (i4 != languageSelectActivity.n) {
                            tsbVar.setTopPadding(0);
                            tsbVar.setBottomPadding(16);
                            break;
                        } else {
                            tsbVar.setText(ag6.M0(2131743550, null));
                            tsbVar.setTopPadding(11);
                            tsbVar.setBottomPadding(16);
                            break;
                        }
                    }
                }
                break;
            default:
                vk9 vk9Var = (vk9) eVar;
                int i6 = ue9Var.f;
                View view3 = ue9Var.a;
                if (i6 == 0) {
                    isb isbVar = (isb) view3;
                    if (z3) {
                        if (i4 >= 0 && i4 < vk9Var.f.size()) {
                            fccVar = (fcc) vk9Var.f.get(i4);
                        }
                        break;
                    } else {
                        int i7 = vk9Var.e;
                        if (i7 >= 0 && i4 > i7) {
                            i4--;
                        }
                        if (i4 >= 0 && i4 < vk9Var.h.size()) {
                            fccVar = (fcc) vk9Var.h.get(i4);
                            break;
                        }
                        z2 = false;
                    }
                    if (fccVar != null) {
                        String str3 = fccVar.c;
                        if (str3 == null) {
                            str3 = fccVar.b;
                        }
                        isbVar.b(str3, fccVar.b, false, !z2);
                        isbVar.setChecked(vk9Var.r.contains(fccVar.a));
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
        bubVar.c(M02, charSequence, true, false);
    }

    @Override // yd9
    public final ue9 x(ViewGroup viewGroup, int i) {
        View view;
        View view2;
        byte b = this.c;
        Context context = this.d;
        switch (b) {
            case 0:
                if (i != 0) {
                    view = i != 2 ? i != 3 ? (i == 4 || i == 5) ? new bub(context) : i != 6 ? new mja(context, (io9) null) : new tsb(context) : new pj5(context) : new hsb(context);
                } else {
                    gtb gtbVar = new gtb(context);
                    gtbVar.e = 50;
                    gtbVar.n = (byte) 21;
                    TextView textView = new TextView(context);
                    gtbVar.a = textView;
                    jwb.X(textView, lvb.G6, null);
                    xq8.w(textView, 1, 16.0f, 1, 1);
                    textView.setSingleLine(true);
                    textView.setGravity((ag6.a0 ? 5 : 3) | 16);
                    TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
                    textView.setEllipsize(truncateAt);
                    boolean z = ag6.a0;
                    gtbVar.addView(textView, j0f.d(-1, -1.0f, (z ? 5 : 3) | 48, z ? 21.0f : 64.0f, 0.0f, z ? 64.0f : 21.0f, 0.0f));
                    TextView textView2 = new TextView(context);
                    gtbVar.b = textView2;
                    jwb.X(textView2, lvb.z6, null);
                    textView2.setTextSize(1, 13.0f);
                    textView2.setGravity(ag6.a0 ? 5 : 3);
                    textView2.setLines(1);
                    textView2.setMaxLines(1);
                    textView2.setSingleLine(true);
                    textView2.setPadding(0, 0, 0, 0);
                    textView2.setEllipsize(truncateAt);
                    boolean z2 = ag6.a0;
                    gtbVar.addView(textView2, j0f.d(-2, -2.0f, (z2 ? 5 : 3) | 48, z2 ? 21.0f : 64.0f, 36.0f, z2 ? 64.0f : 21.0f, 0.0f));
                    RadioButton radioButton = new RadioButton(context);
                    gtbVar.c = radioButton;
                    radioButton.setSize(pl.M(20.0f));
                    jwb.O(radioButton, lvb.g7, lvb.h7, null);
                    gtbVar.addView(radioButton, j0f.d(20, 20.0f, (ag6.a0 ? 5 : 3) | 16, 22.0f, 0.0f, 22.0f, 0.0f));
                    gtbVar.h = ag6.a0;
                    gtbVar.setClipChildren(false);
                    view = gtbVar;
                }
                return new dd9(view);
            default:
                if (i == 0) {
                    view2 = new isb(context);
                } else if (i != 2) {
                    view2 = new mja(context, (io9) null);
                } else {
                    pj5 pj5Var = new pj5(context);
                    pj5Var.setText(ag6.M0(2131752081, null));
                    view2 = pj5Var;
                }
                return new dd9(view2);
        }
    }

    @Override // yd9
    public final void y(ue9 ue9Var) {
        switch (this.c) {
            case 0:
                View view = ue9Var.a;
                if (view instanceof gtb) {
                    ((gtb) view).c();
                    break;
                }
                break;
        }
    }
}
