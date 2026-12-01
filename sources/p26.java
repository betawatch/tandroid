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

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public final class p26 extends tb9 {
    public final /* synthetic */ byte c;
    public final Context d;
    public final boolean e;
    public final /* synthetic */ e f;

    public /* synthetic */ p26(e eVar, Context context, boolean z, byte b) {
        this.c = b;
        this.f = eVar;
        this.d = context;
        this.e = z;
    }

    @Override // tb9
    public final boolean D(zc9 zc9Var) {
        switch (this.c) {
            case 0:
                int i = zc9Var.f;
                if (i == 0 || i == 4 || i == 5 || i == 2) {
                    break;
                }
                break;
            default:
                if (zc9Var.f == 0) {
                    break;
                }
                break;
        }
        return true;
    }

    @Override // cc9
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
                zi9 zi9Var = (zi9) eVar;
                if (!z) {
                    return zi9Var.h.size() + (zi9Var.e < 0 ? 0 : 1);
                }
                ArrayList arrayList2 = zi9Var.f;
                if (arrayList2 != null) {
                    return arrayList2.size();
                }
                return 0;
        }
    }

    @Override // cc9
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
                if (z || i != ((zi9) eVar).e) {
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
    @Override // cc9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void t(zc9 zc9Var, int i) {
        re6 re6Var;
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
        z9c z9cVar = null;
        charSequence = null;
        e eVar = this.f;
        switch (b) {
            case 0:
                LanguageSelectActivity languageSelectActivity = (LanguageSelectActivity) eVar;
                int i5 = zc9Var.f;
                View view = zc9Var.a;
                if (i5 == 0) {
                    if (!z3) {
                        i4 -= languageSelectActivity.r;
                    }
                    arb arbVar = (arb) view;
                    arbVar.c();
                    if (!z3) {
                        if (!languageSelectActivity.h.isEmpty() && i4 >= 0 && i4 < languageSelectActivity.h.size()) {
                            re6Var = (re6) languageSelectActivity.h.get(i4);
                            break;
                        } else {
                            if (!languageSelectActivity.h.isEmpty()) {
                                i4 = et2.k(1, i4, languageSelectActivity.h);
                            }
                            re6Var = (i4 < 0 || i4 >= languageSelectActivity.f.size()) ? null : (re6) languageSelectActivity.f.get(i4);
                            break;
                        }
                    } else {
                        re6Var = (i4 < 0 || i4 >= languageSelectActivity.e.size()) ? null : (re6) languageSelectActivity.e.get(i4);
                        break;
                    }
                    if (re6Var != null) {
                        boolean h = re6Var.h();
                        String str = re6Var.a;
                        if (h) {
                            arbVar.b(String.format("%1$s (%2$s)", str, ue6.M0(2131748797, null)), re6Var.b, !z);
                        } else {
                            arbVar.b(str, re6Var.b, !z);
                        }
                    }
                    arbVar.setChecked(re6Var == ue6.D0().B);
                    break;
                } else {
                    if (i5 == 2) {
                        bqb bqbVar = (bqb) view;
                        View view2 = bqbVar.e;
                        TextView textView = bqbVar.d;
                        TextView textView2 = bqbVar.c;
                        boolean z4 = bqbVar.I;
                        boolean z5 = ue6.a0;
                        if (z4 != z5) {
                            bqbVar.I = z5;
                            textView2.setGravity((z5 ? 5 : 3) | 16);
                            bqbVar.removeView(textView2);
                            boolean z6 = ue6.a0;
                            bqbVar.addView(textView2, vxe.d(-1, -1.0f, (z6 ? 5 : 3) | 48, z6 ? 70.0f : bqbVar.F, 0.0f, z6 ? bqbVar.F : 70.0f, 0.0f));
                            textView.setGravity(ue6.a0 ? 5 : 3);
                            bqbVar.removeView(textView);
                            boolean z7 = ue6.a0;
                            bqbVar.addView(textView, vxe.d(-2, -2.0f, (z7 ? 5 : 3) | 48, z7 ? 64.0f : bqbVar.F, 36.0f, z7 ? bqbVar.F : 64.0f, 0.0f));
                            bqbVar.removeView(view2);
                            bqbVar.addView(view2, vxe.d(37, 20.0f, (ue6.a0 ? 3 : 5) | 16, 22.0f, 0.0f, 22.0f, 0.0f));
                        }
                        i2 = languageSelectActivity.manualTranslationPosition;
                        if (i4 != i2) {
                            i3 = languageSelectActivity.autoTranslationPosition;
                            if (i4 == i3) {
                                CharSequence M0 = ue6.M0(2131745044, null);
                                boolean f0 = languageSelectActivity.f0();
                                if (!languageSelectActivity.g0() && !languageSelectActivity.f0()) {
                                    r6 = false;
                                }
                                bqbVar.f(M0, f0, r6);
                                bqbVar.setCheckBoxIcon(languageSelectActivity.getUserConfig().p() ? 0 : R.drawable.permission_locked);
                                break;
                            }
                        } else {
                            bqbVar.f(ue6.M0(2131745045, null), languageSelectActivity.g0(), true);
                            bqbVar.setCheckBoxIcon(0);
                            break;
                        }
                    } else if (i5 == 3) {
                        ((li5) view).setText(ue6.M0((i4 == 0 && (languageSelectActivity.getMessagesController().N2() || languageSelectActivity.getMessagesController().M2())) ? 2131743600 : 2131748800, null));
                        break;
                    } else if (i5 == 4) {
                        vrb vrbVar = (vrb) view;
                        vrbVar.d();
                        HashSet c0 = zi9.c0();
                        String M02 = ue6.M0(2131751315, null);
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
                                        String z0 = w8c.z0(w8c.E0(str2, zArr, null));
                                        if (z0 != null) {
                                            sb2.append(z0);
                                            objArr = false;
                                        }
                                    }
                                    sb = sb2.toString();
                                    try {
                                        float measureText = vrbVar.getValueTextView().getPaint().measureText(sb);
                                        Point point = gl.q;
                                        break;
                                    } catch (Exception unused) {
                                        break;
                                    }
                                } else {
                                    charSequence = w8c.z0(w8c.E0((String) c0.iterator().next(), zArr, null));
                                }
                            } else {
                                charSequence = "";
                            }
                        } catch (Exception unused2) {
                        }
                        if (charSequence == null) {
                            charSequence = String.format(ue6.J0(c0.size(), "Languages"), Integer.valueOf(c0.size()));
                        }
                        vrbVar.c(M02, charSequence, true, false);
                        break;
                    } else if (i5 == 5) {
                        ((vrb) view).d();
                        break;
                    } else if (i5 == 6) {
                        nqb nqbVar = (nqb) view;
                        hf1 hf1Var = nqbVar.a;
                        boolean z8 = nqbVar.n;
                        boolean z9 = ue6.a0;
                        if (z8 != z9) {
                            nqbVar.n = z9;
                            hf1Var.setGravity(z9 ? 5 : 3);
                            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) hf1Var.getLayoutParams();
                            layoutParams.gravity = (ue6.a0 ? 5 : 3) | 48;
                            hf1Var.setLayoutParams(layoutParams);
                        }
                        if (i4 != languageSelectActivity.n) {
                            nqbVar.setTopPadding(0);
                            nqbVar.setBottomPadding(16);
                            break;
                        } else {
                            nqbVar.setText(ue6.M0(2131743599, null));
                            nqbVar.setTopPadding(11);
                            nqbVar.setBottomPadding(16);
                            break;
                        }
                    }
                }
                break;
            default:
                zi9 zi9Var = (zi9) eVar;
                int i6 = zc9Var.f;
                View view3 = zc9Var.a;
                if (i6 == 0) {
                    cqb cqbVar = (cqb) view3;
                    if (z3) {
                        if (i4 >= 0 && i4 < zi9Var.f.size()) {
                            z9cVar = (z9c) zi9Var.f.get(i4);
                        }
                        break;
                    } else {
                        int i7 = zi9Var.e;
                        if (i7 >= 0 && i4 > i7) {
                            i4--;
                        }
                        if (i4 >= 0 && i4 < zi9Var.h.size()) {
                            z9cVar = (z9c) zi9Var.h.get(i4);
                            break;
                        }
                        z2 = false;
                    }
                    if (z9cVar != null) {
                        String str3 = z9cVar.c;
                        if (str3 == null) {
                            str3 = z9cVar.b;
                        }
                        cqbVar.b(str3, z9cVar.b, false, !z2);
                        cqbVar.setChecked(zi9Var.r.contains(z9cVar.a));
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
        vrbVar.c(M02, charSequence, true, false);
    }

    @Override // cc9
    public final zc9 x(ViewGroup viewGroup, int i) {
        View view;
        View view2;
        byte b = this.c;
        Context context = this.d;
        switch (b) {
            case 0:
                if (i != 0) {
                    view = i != 2 ? i != 3 ? (i == 4 || i == 5) ? new vrb(context) : i != 6 ? new pha(context, (nm9) null) : new nqb(context) : new li5(context) : new bqb(context);
                } else {
                    arb arbVar = new arb(context);
                    arbVar.e = 50;
                    arbVar.n = (byte) 21;
                    TextView textView = new TextView(context);
                    arbVar.a = textView;
                    cub.X(textView, etb.G6, null);
                    zo8.w(textView, 1, 16.0f, 1, 1);
                    textView.setSingleLine(true);
                    textView.setGravity((ue6.a0 ? 5 : 3) | 16);
                    TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
                    textView.setEllipsize(truncateAt);
                    boolean z = ue6.a0;
                    arbVar.addView(textView, vxe.d(-1, -1.0f, (z ? 5 : 3) | 48, z ? 21.0f : 64.0f, 0.0f, z ? 64.0f : 21.0f, 0.0f));
                    TextView textView2 = new TextView(context);
                    arbVar.b = textView2;
                    cub.X(textView2, etb.z6, null);
                    textView2.setTextSize(1, 13.0f);
                    textView2.setGravity(ue6.a0 ? 5 : 3);
                    textView2.setLines(1);
                    textView2.setMaxLines(1);
                    textView2.setSingleLine(true);
                    textView2.setPadding(0, 0, 0, 0);
                    textView2.setEllipsize(truncateAt);
                    boolean z2 = ue6.a0;
                    arbVar.addView(textView2, vxe.d(-2, -2.0f, (z2 ? 5 : 3) | 48, z2 ? 21.0f : 64.0f, 36.0f, z2 ? 64.0f : 21.0f, 0.0f));
                    RadioButton radioButton = new RadioButton(context);
                    arbVar.c = radioButton;
                    radioButton.setSize(gl.M(20.0f));
                    cub.O(radioButton, etb.g7, etb.h7, null);
                    arbVar.addView(radioButton, vxe.d(20, 20.0f, (ue6.a0 ? 5 : 3) | 16, 22.0f, 0.0f, 22.0f, 0.0f));
                    arbVar.h = ue6.a0;
                    arbVar.setClipChildren(false);
                    view = arbVar;
                }
                return new eb9(view);
            default:
                if (i == 0) {
                    view2 = new cqb(context);
                } else if (i != 2) {
                    view2 = new pha(context, (nm9) null);
                } else {
                    li5 li5Var = new li5(context);
                    li5Var.setText(ue6.M0(2131752081, null));
                    view2 = li5Var;
                }
                return new eb9(view2);
        }
    }

    @Override // cc9
    public final void y(zc9 zc9Var) {
        switch (this.c) {
            case 0:
                View view = zc9Var.a;
                if (view instanceof arb) {
                    ((arb) view).c();
                    break;
                }
                break;
        }
    }
}
