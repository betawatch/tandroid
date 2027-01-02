// default package

import android.view.View;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class t96 extends jy9 {
    public final /* synthetic */ byte d;
    public final /* synthetic */ View e;

    public /* synthetic */ t96(View view, byte b) {
        this.d = b;
        this.e = view;
    }

    @Override // jy9
    public final boolean a() {
        return i() > 0;
    }

    @Override // jy9
    public final boolean b() {
        return i() < h();
    }

    @Override // jy9
    public final void c(boolean z) {
        int i;
        int max;
        switch (this.d) {
            case 0:
                i = 5;
                break;
            default:
                i = 1;
                break;
        }
        if (z) {
            i *= -1;
        }
        int min = Math.min(h(), Math.max(0, i() + i));
        switch (this.d) {
            case 0:
                ly9 ly9Var = ((v96) this.e).h;
                float f = min / 100.0f;
                ly9Var.y.n(true, f);
                ly9Var.setProgress(f);
                break;
            case 1:
                if (((sf8) this.e).s.n8 > 0 && (max = Math.max(0, Math.min(((sf8) this.e).s.n8 - 1, min))) != ((sf8) this.e).s.m8) {
                    sf8 sf8Var = (sf8) this.e;
                    sf8Var.r = sf8Var.s.m8;
                    ((sf8) this.e).s.m8 = max;
                    ((sf8) this.e).s.O();
                    ((sf8) this.e).invalidate();
                    int i2 = ((sf8) this.e).s.m8;
                    sf8 sf8Var2 = (sf8) this.e;
                    if (i2 != sf8Var2.r) {
                        sf8Var2.s.y1(1);
                        break;
                    }
                }
                break;
            default:
                ((jla) this.e).setOption(min);
                break;
        }
    }

    @Override // jy9
    public final CharSequence d() {
        switch (this.d) {
            case 1:
                StringBuilder sb = new StringBuilder(md6.M0(2131754730, "AccDescrVideoQuality"));
                if (((sf8) this.e).s.n8 > 0) {
                    sb.append(", ");
                    sb.append(((sf8) this.e).s.m8 + 1);
                    sb.append(" / ");
                    sb.append(((sf8) this.e).s.n8);
                }
                sb.append(", ");
                sb.append(((sf8) this.e).h);
                sb.append(" – ");
                sb.append(((sf8) this.e).n);
                return sb.toString();
            case 2:
                jla jlaVar = (jla) this.e;
                int i = jlaVar.M;
                String[] strArr = jlaVar.J;
                if (i < strArr.length) {
                    return strArr[i];
                }
                return null;
            default:
                return super.d();
        }
    }

    @Override // jy9
    public final void e(View view, AccessibilityNodeInfo accessibilityNodeInfo) {
        switch (this.d) {
            case 0:
                super.e(view, accessibilityNodeInfo);
                accessibilityNodeInfo.setEnabled(true);
                break;
            default:
                super.e(view, accessibilityNodeInfo);
                break;
        }
    }

    public final int h() {
        switch (this.d) {
            case 0:
                return 100;
            case 1:
                return Math.max(0, ((sf8) this.e).s.n8 - 1);
            default:
                return ((jla) this.e).J.length - 1;
        }
    }

    public final int i() {
        switch (this.d) {
            case 0:
                return a3i.c();
            case 1:
                return ((sf8) this.e).s.m8;
            default:
                return ((jla) this.e).M;
        }
    }

    @Override // android.view.View.AccessibilityDelegate
    public final void onPopulateAccessibilityEvent(View view, AccessibilityEvent accessibilityEvent) {
        switch (this.d) {
            case 0:
                super.onPopulateAccessibilityEvent(view, accessibilityEvent);
                StringBuilder sb = new StringBuilder(md6.M0(2131748504, null));
                sb.append(", ");
                int c = a3i.c();
                if (c <= 0) {
                    sb.append(md6.M0(2131748512, null));
                } else if (c >= 100) {
                    sb.append(md6.M0(2131748511, null));
                } else {
                    sb.append(md6.a0(null, null, 2131754844, Integer.valueOf(Math.round(c))));
                }
                accessibilityEvent.setContentDescription(sb);
                ((v96) this.e).setContentDescription(sb);
                break;
            default:
                super.onPopulateAccessibilityEvent(view, accessibilityEvent);
                break;
        }
    }
}
