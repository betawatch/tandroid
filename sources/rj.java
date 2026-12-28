// default package

import android.animation.ObjectAnimator;
import android.text.Editable;
import android.text.Spannable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.text.style.CharacterStyle;
import android.text.style.ParagraphStyle;
import android.text.style.SuggestionSpan;
import android.util.Pair;
import android.view.ViewGroup;
import java.util.HashMap;
import java.util.Map;
import org.telegram.messenger.Utilities;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class rj implements TextWatcher {
    public final /* synthetic */ byte a;
    public int b;
    public boolean c;
    public Object d;

    public rj(px3 px3Var, int i, boolean z) {
        this.a = (byte) 2;
        this.d = px3Var;
        this.b = i;
        this.c = z;
    }

    @Override // android.text.TextWatcher
    public final void afterTextChanged(Editable editable) {
        boolean z;
        switch (this.a) {
            case 0:
                pk pkVar = (pk) this.d;
                if (!this.c) {
                    int length = editable.length();
                    int i = this.b;
                    if (length > i) {
                        this.c = true;
                        editable.delete(i, editable.length());
                        nm.E3(pkVar);
                        try {
                            pkVar.performHapticFeedback(3, 2);
                        } catch (Exception unused) {
                        }
                        this.c = false;
                        break;
                    }
                }
                break;
            case 1:
                ed1 ed1Var = (ed1) this.d;
                xc1 xc1Var = ed1Var.g0;
                vo voVar = ed1Var.w;
                ed1Var.x = Character.codePointCount(editable, 0, editable.length());
                int captionLimit = ed1Var.getCaptionLimit();
                int i2 = ed1Var.x;
                String valueOf = i2 + 25 > captionLimit ? String.valueOf(captionLimit - i2) : null;
                voVar.a();
                voVar.setText(valueOf);
                voVar.setTextColor(ed1Var.x >= captionLimit ? -1280137 : -1);
                if (ed1Var.x > captionLimit && !b6f.h(ed1Var.b0).p() && ed1Var.x < ed1Var.getCaptionPremiumLimit() && ed1Var.x > this.b && (ed1Var.e() || gj7.w1(ed1Var.b0).T3())) {
                    int i3 = -ed1Var.R;
                    ed1Var.R = i3;
                    nm.F3(i3, voVar, null);
                    oy0.H.a();
                }
                int i4 = ed1Var.x;
                this.b = i4;
                z = i4 > captionLimit;
                if (z != this.c) {
                    ed1Var.q(z);
                }
                this.c = z;
                if (!ed1Var.c0) {
                    nm.r(xc1Var);
                    nm.i3(xc1Var, 1500L);
                }
                ed1Var.c0 = false;
                nm.h3(new nt0(this, (byte) 22));
                break;
            case 2:
                int i5 = this.b;
                px3 px3Var = (px3) this.d;
                ox3 ox3Var = px3Var.d;
                if (!px3Var.c) {
                    if (i5 > 0 && editable != null && editable.length() > i5) {
                        px3Var.c = true;
                        ox3Var.setText(editable.subSequence(0, i5));
                        ox3Var.setSelection(ox3Var.length());
                        px3Var.c = false;
                    }
                    px3Var.b(editable);
                }
                if (!this.c) {
                    while (true) {
                        int indexOf = editable.toString().indexOf("\n");
                        if (indexOf < 0) {
                            break;
                        } else {
                            editable.delete(indexOf, indexOf + 1);
                        }
                    }
                }
                break;
            case 3:
                break;
            default:
                qm6 qm6Var = (qm6) this.d;
                l7 l7Var = qm6Var.c;
                if (!this.c) {
                    qm6Var.q(true);
                    nm.r(qm6Var.c0);
                    qm6Var.n(false);
                    if (TextUtils.isEmpty(editable)) {
                        qm6Var.H = false;
                    }
                    if (!qm6Var.o(editable.toString())) {
                        qm6Var.s(true);
                        this.c = true;
                        z = l7Var.getSelectionEnd() >= l7Var.getText().length();
                        if (!qm6Var.H) {
                            String str = qm6Var.O;
                            l7Var.setText(str.substring(0, Utilities.j(this.b, str.length(), 0)));
                            if (z) {
                                l7Var.setSelection(l7Var.getText().length());
                            }
                        }
                        this.c = false;
                        break;
                    }
                }
                break;
        }
    }

    @Override // android.text.TextWatcher
    public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        switch (this.a) {
            case 0:
                break;
            case 1:
                ed1 ed1Var = (ed1) this.d;
                ObjectAnimator objectAnimator = ed1Var.j0;
                if (objectAnimator == null || !objectAnimator.isRunning()) {
                    ed1Var.e0 = ed1Var.f.getEditText().getScrollY();
                    ed1Var.d0 = true;
                    break;
                }
                break;
            case 2:
                px3 px3Var = (px3) this.d;
                if (!px3Var.c) {
                    px3Var.r = false;
                    break;
                }
                break;
            case 3:
                if (!this.c) {
                    HashMap hashMap = new HashMap();
                    boolean z = charSequence instanceof Spannable;
                    if (z) {
                        Spannable spannable = (Spannable) charSequence;
                        CharacterStyle[] characterStyleArr = (CharacterStyle[]) spannable.getSpans(0, spannable.length(), CharacterStyle.class);
                        ParagraphStyle[] paragraphStyleArr = (ParagraphStyle[]) spannable.getSpans(0, spannable.length(), ParagraphStyle.class);
                        if (characterStyleArr != null && characterStyleArr.length > 0) {
                            for (CharacterStyle characterStyle : characterStyleArr) {
                                if (characterStyle != null && !(characterStyle instanceof SuggestionSpan)) {
                                    hashMap.put(characterStyle, new Pair(Integer.valueOf(spannable.getSpanStart(characterStyle)), Integer.valueOf(spannable.getSpanEnd(characterStyle))));
                                }
                            }
                        }
                        if (paragraphStyleArr != null && paragraphStyleArr.length > 0) {
                            for (ParagraphStyle paragraphStyle : paragraphStyleArr) {
                                if (paragraphStyle != null && !(paragraphStyle instanceof SuggestionSpan)) {
                                    hashMap.put(paragraphStyle, new Pair(Integer.valueOf(spannable.getSpanStart(paragraphStyle)), Integer.valueOf(spannable.getSpanEnd(paragraphStyle))));
                                }
                            }
                        }
                    }
                    this.d = hashMap;
                    this.b = z ? ((SuggestionSpan[]) ((Spannable) charSequence).getSpans(0, charSequence.length(), SuggestionSpan.class)).length : 0;
                    break;
                }
                break;
            default:
                if (!this.c && charSequence != null && ((qm6) this.d).O != null) {
                    this.b = qm6.t(charSequence.toString()).length();
                    break;
                }
                break;
        }
    }

    @Override // android.text.TextWatcher
    public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        switch (this.a) {
            case 1:
                ed1 ed1Var = (ed1) this.d;
                zc1 zc1Var = ed1Var.f;
                if (!zc1Var.getEditText().h) {
                    if (ed1Var.Q == null) {
                        ad1 ad1Var = new ad1(ed1Var, ed1Var.getContext(), ed1Var.y, LaunchActivity.R(), new x73(), (byte) 0);
                        ed1Var.Q = ad1Var;
                        ed1Var.a0 = new xn0(ed1Var.S, ad1Var, 0, false);
                        ed1Var.Q.p(new yu9((Object) ed1Var, (byte) 15));
                        kn0 kn0Var = ed1Var.k0;
                        if (kn0Var != null) {
                            ad1 ad1Var2 = ed1Var.Q;
                            in0 c = kn0Var.c(ad1Var2, null, false);
                            c.q(ksg.i(ed1Var.a));
                            ad1Var2.setBackgroundDrawable(c);
                        }
                        ed1Var.b.addView(ed1Var.Q, nqh.e(-1, -1, 83));
                        ed1Var.w();
                    }
                    if (ed1Var.Q.getAdapter() != null) {
                        x77 adapter = ed1Var.Q.getAdapter();
                        gj7.w1(ed1Var.b0).b2(Long.valueOf(ed1Var.y));
                        tub O0 = gj7.w1(ed1Var.b0).O0(Long.valueOf(-ed1Var.y));
                        adapter.getClass();
                        adapter.p0 = O0;
                        ed1Var.Q.getAdapter().U(charSequence, zc1Var.getEditText().getSelectionStart(), null, false, false);
                        break;
                    }
                }
                break;
            case 3:
                if (!this.c) {
                    boolean z = charSequence instanceof Spannable;
                    int length = z ? ((SuggestionSpan[]) ((Spannable) charSequence).getSpans(0, charSequence.length(), SuggestionSpan.class)).length : 0;
                    HashMap hashMap = (HashMap) this.d;
                    if (hashMap != null) {
                        if ((length > 0 || this.b > 0) && i == 0 && i2 == i3) {
                            this.c = true;
                            if (z) {
                                Spannable spannable = (Spannable) charSequence;
                                for (Map.Entry entry : hashMap.entrySet()) {
                                    if (spannable.getSpanStart(entry.getKey()) == -1) {
                                        spannable.setSpan(entry.getKey(), ((Integer) ((Pair) entry.getValue()).first).intValue(), ((Integer) ((Pair) entry.getValue()).second).intValue(), 33);
                                    }
                                }
                            }
                            this.c = false;
                            break;
                        }
                    }
                }
                break;
        }
    }

    public /* synthetic */ rj(ViewGroup viewGroup, byte b) {
        this.a = b;
        this.d = viewGroup;
    }

    public /* synthetic */ rj() {
        this.a = (byte) 3;
    }

    public rj(int i, pk pkVar) {
        this.a = (byte) 0;
        this.b = i;
        this.d = pkVar;
    }

    private final void a(Editable editable) {
    }

    private final void b(int i, int i2, int i3, CharSequence charSequence) {
    }

    private final void c(int i, int i2, int i3, CharSequence charSequence) {
    }

    private final void d(int i, int i2, int i3, CharSequence charSequence) {
    }

    private final void e(int i, int i2, int i3, CharSequence charSequence) {
    }
}
