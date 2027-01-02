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

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class tj implements TextWatcher {
    public final /* synthetic */ byte a;
    public int b;
    public boolean c;
    public Object d;

    public tj(qu3 qu3Var, int i, boolean z) {
        this.a = (byte) 2;
        this.d = qu3Var;
        this.b = i;
        this.c = z;
    }

    @Override // android.text.TextWatcher
    public final void afterTextChanged(Editable editable) {
        boolean z;
        switch (this.a) {
            case 0:
                rk rkVar = (rk) this.d;
                if (!this.c) {
                    int length = editable.length();
                    int i = this.b;
                    if (length > i) {
                        this.c = true;
                        editable.delete(i, editable.length());
                        pm.E3(rkVar);
                        try {
                            rkVar.performHapticFeedback(3, 2);
                        } catch (Exception unused) {
                        }
                        this.c = false;
                        break;
                    }
                }
                break;
            case 1:
                kc1 kc1Var = (kc1) this.d;
                dc1 dc1Var = kc1Var.g0;
                xo xoVar = kc1Var.w;
                kc1Var.x = Character.codePointCount(editable, 0, editable.length());
                int captionLimit = kc1Var.getCaptionLimit();
                int i2 = kc1Var.x;
                String valueOf = i2 + 25 > captionLimit ? String.valueOf(captionLimit - i2) : null;
                xoVar.a();
                xoVar.setText(valueOf);
                xoVar.setTextColor(kc1Var.x >= captionLimit ? -1280137 : -1);
                if (kc1Var.x > captionLimit && !yhf.h(kc1Var.b0).p() && kc1Var.x < kc1Var.getCaptionPremiumLimit() && kc1Var.x > this.b && (kc1Var.e() || rd7.w1(kc1Var.b0).R3())) {
                    int i3 = -kc1Var.R;
                    kc1Var.R = i3;
                    pm.F3(i3, xoVar, null);
                    yx0.H.a();
                }
                int i4 = kc1Var.x;
                this.b = i4;
                z = i4 > captionLimit;
                if (z != this.c) {
                    kc1Var.q(z);
                }
                this.c = z;
                if (!kc1Var.c0) {
                    pm.r(dc1Var);
                    pm.i3(dc1Var, 1500L);
                }
                kc1Var.c0 = false;
                pm.h3(new zs0(this, (byte) 22));
                break;
            case 2:
                int i5 = this.b;
                qu3 qu3Var = (qu3) this.d;
                pu3 pu3Var = qu3Var.d;
                if (!qu3Var.c) {
                    if (i5 > 0 && editable != null && editable.length() > i5) {
                        qu3Var.c = true;
                        pu3Var.setText(editable.subSequence(0, i5));
                        pu3Var.setSelection(pu3Var.length());
                        qu3Var.c = false;
                    }
                    qu3Var.b(editable);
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
                qh6 qh6Var = (qh6) this.d;
                n7 n7Var = qh6Var.c;
                if (!this.c) {
                    qh6Var.p(true);
                    pm.r(qh6Var.c0);
                    qh6Var.n(false);
                    if (TextUtils.isEmpty(editable)) {
                        qh6Var.H = false;
                    }
                    if (!qh6Var.o(editable.toString())) {
                        qh6Var.r(true);
                        this.c = true;
                        z = n7Var.getSelectionEnd() >= n7Var.getText().length();
                        if (!qh6Var.H) {
                            String str = qh6Var.O;
                            n7Var.setText(str.substring(0, Utilities.j(this.b, str.length(), 0)));
                            if (z) {
                                n7Var.setSelection(n7Var.getText().length());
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
                kc1 kc1Var = (kc1) this.d;
                ObjectAnimator objectAnimator = kc1Var.j0;
                if (objectAnimator == null || !objectAnimator.isRunning()) {
                    kc1Var.e0 = kc1Var.f.getEditText().getScrollY();
                    kc1Var.d0 = true;
                    break;
                }
                break;
            case 2:
                qu3 qu3Var = (qu3) this.d;
                if (!qu3Var.c) {
                    qu3Var.r = false;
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
                if (!this.c && charSequence != null && ((qh6) this.d).O != null) {
                    this.b = qh6.s(charSequence.toString()).length();
                    break;
                }
                break;
        }
    }

    @Override // android.text.TextWatcher
    public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        switch (this.a) {
            case 1:
                kc1 kc1Var = (kc1) this.d;
                fc1 fc1Var = kc1Var.f;
                if (!fc1Var.getEditText().h) {
                    if (kc1Var.Q == null) {
                        gc1 gc1Var = new gc1(kc1Var, kc1Var.getContext(), kc1Var.y, LaunchActivity.R(), new e53(), (byte) 0);
                        kc1Var.Q = gc1Var;
                        kc1Var.a0 = new on0(kc1Var.S, gc1Var, 0, false);
                        kc1Var.Q.p(new t25(kc1Var));
                        bn0 bn0Var = kc1Var.k0;
                        if (bn0Var != null) {
                            gc1 gc1Var2 = kc1Var.Q;
                            zm0 c = bn0Var.c(gc1Var2, null, false);
                            c.q(n3h.i(kc1Var.a));
                            gc1Var2.setBackgroundDrawable(c);
                        }
                        kc1Var.b.addView(kc1Var.Q, f2i.e(-1, -1, 83));
                        kc1Var.w();
                    }
                    if (kc1Var.Q.getAdapter() != null) {
                        u27 adapter = kc1Var.Q.getAdapter();
                        rd7.w1(kc1Var.b0).b2(Long.valueOf(kc1Var.y));
                        jlb O0 = rd7.w1(kc1Var.b0).O0(Long.valueOf(-kc1Var.y));
                        adapter.getClass();
                        adapter.p0 = O0;
                        kc1Var.Q.getAdapter().U(charSequence, fc1Var.getEditText().getSelectionStart(), null, false, false);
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

    public /* synthetic */ tj(ViewGroup viewGroup, byte b) {
        this.a = b;
        this.d = viewGroup;
    }

    public /* synthetic */ tj() {
        this.a = (byte) 3;
    }

    public tj(int i, rk rkVar) {
        this.a = (byte) 0;
        this.b = i;
        this.d = rkVar;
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
