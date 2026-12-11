// default package

import android.view.View;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class ee6 extends j6a {
    public final /* synthetic */ byte d;
    public final /* synthetic */ View e;

    public /* synthetic */ ee6(View view, byte b) {
        this.d = b;
        this.e = view;
    }

    @Override // j6a
    public final boolean a() {
        return i() > 0;
    }

    @Override // j6a
    public final boolean b() {
        return i() < h();
    }

    @Override // j6a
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
                l6a l6aVar = ((ge6) this.e).h;
                float f = min / 100.0f;
                l6aVar.y.m(true, f);
                l6aVar.setProgress(f);
                break;
            case 1:
                if (((wk8) this.e).s.g8 > 0 && (max = Math.max(0, Math.min(((wk8) this.e).s.g8 - 1, min))) != ((wk8) this.e).s.f8) {
                    wk8 wk8Var = (wk8) this.e;
                    wk8Var.r = wk8Var.s.f8;
                    ((wk8) this.e).s.f8 = max;
                    ((wk8) this.e).s.O();
                    ((wk8) this.e).invalidate();
                    int i2 = ((wk8) this.e).s.f8;
                    wk8 wk8Var2 = (wk8) this.e;
                    if (i2 != wk8Var2.r) {
                        wk8Var2.s.x1(1);
                        break;
                    }
                }
                break;
            default:
                ((eva) this.e).setOption(min);
                break;
        }
    }

    @Override // j6a
    public final CharSequence d() {
        switch (this.d) {
            case 1:
                StringBuilder sb = new StringBuilder(jh6.M0(2131754730, "AccDescrVideoQuality"));
                if (((wk8) this.e).s.g8 > 0) {
                    sb.append(", ");
                    sb.append(((wk8) this.e).s.f8 + 1);
                    sb.append(" / ");
                    sb.append(((wk8) this.e).s.g8);
                }
                sb.append(", ");
                sb.append(((wk8) this.e).h);
                sb.append(" – ");
                sb.append(((wk8) this.e).n);
                return sb.toString();
            case 2:
                eva evaVar = (eva) this.e;
                int i = evaVar.J;
                String[] strArr = evaVar.G;
                if (i < strArr.length) {
                    return strArr[i];
                }
                return null;
            default:
                return super.d();
        }
    }

    @Override // j6a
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
                return Math.max(0, ((wk8) this.e).s.g8 - 1);
            default:
                return ((eva) this.e).G.length - 1;
        }
    }

    public final int i() {
        switch (this.d) {
            case 0:
                return ae6.c();
            case 1:
                return ((wk8) this.e).s.f8;
            default:
                return ((eva) this.e).J;
        }
    }

    @Override // android.view.View.AccessibilityDelegate
    public final void onPopulateAccessibilityEvent(View view, AccessibilityEvent accessibilityEvent) {
        switch (this.d) {
            case 0:
                super.onPopulateAccessibilityEvent(view, accessibilityEvent);
                StringBuilder sb = new StringBuilder(jh6.M0(2131748595, null));
                sb.append(", ");
                int c = ae6.c();
                if (c <= 0) {
                    sb.append(jh6.M0(2131748603, null));
                } else if (c >= 100) {
                    sb.append(jh6.M0(2131748602, null));
                } else {
                    sb.append(jh6.a0(null, null, 2131754844, Integer.valueOf(Math.round(c))));
                }
                accessibilityEvent.setContentDescription(sb);
                ((ge6) this.e).setContentDescription(sb);
                break;
            default:
                super.onPopulateAccessibilityEvent(view, accessibilityEvent);
                break;
        }
    }
}
