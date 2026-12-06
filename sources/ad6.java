// default package

import android.view.View;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class ad6 extends v5a {
    public final /* synthetic */ byte d;
    public final /* synthetic */ View e;

    public /* synthetic */ ad6(View view, byte b) {
        this.d = b;
        this.e = view;
    }

    @Override // v5a
    public final boolean a() {
        return i() > 0;
    }

    @Override // v5a
    public final boolean b() {
        return i() < h();
    }

    @Override // v5a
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
                x5a x5aVar = ((cd6) this.e).h;
                float f = min / 100.0f;
                x5aVar.y.n(true, f);
                x5aVar.setProgress(f);
                break;
            case 1:
                if (((yj8) this.e).s.f8 > 0 && (max = Math.max(0, Math.min(((yj8) this.e).s.f8 - 1, min))) != ((yj8) this.e).s.e8) {
                    yj8 yj8Var = (yj8) this.e;
                    yj8Var.r = yj8Var.s.e8;
                    ((yj8) this.e).s.e8 = max;
                    ((yj8) this.e).s.O();
                    ((yj8) this.e).invalidate();
                    int i2 = ((yj8) this.e).s.e8;
                    yj8 yj8Var2 = (yj8) this.e;
                    if (i2 != yj8Var2.r) {
                        yj8Var2.s.x1(1);
                        break;
                    }
                }
                break;
            default:
                ((nua) this.e).setOption(min);
                break;
        }
    }

    @Override // v5a
    public final CharSequence d() {
        switch (this.d) {
            case 1:
                StringBuilder sb = new StringBuilder(fg6.M0(2131754730, "AccDescrVideoQuality"));
                if (((yj8) this.e).s.f8 > 0) {
                    sb.append(", ");
                    sb.append(((yj8) this.e).s.e8 + 1);
                    sb.append(" / ");
                    sb.append(((yj8) this.e).s.f8);
                }
                sb.append(", ");
                sb.append(((yj8) this.e).h);
                sb.append(" – ");
                sb.append(((yj8) this.e).n);
                return sb.toString();
            case 2:
                nua nuaVar = (nua) this.e;
                int i = nuaVar.J;
                String[] strArr = nuaVar.G;
                if (i < strArr.length) {
                    return strArr[i];
                }
                return null;
            default:
                return super.d();
        }
    }

    @Override // v5a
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
                return Math.max(0, ((yj8) this.e).s.f8 - 1);
            default:
                return ((nua) this.e).G.length - 1;
        }
    }

    public final int i() {
        switch (this.d) {
            case 0:
                return wc6.c();
            case 1:
                return ((yj8) this.e).s.e8;
            default:
                return ((nua) this.e).J;
        }
    }

    @Override // android.view.View.AccessibilityDelegate
    public final void onPopulateAccessibilityEvent(View view, AccessibilityEvent accessibilityEvent) {
        switch (this.d) {
            case 0:
                super.onPopulateAccessibilityEvent(view, accessibilityEvent);
                StringBuilder sb = new StringBuilder(fg6.M0(2131748612, null));
                sb.append(", ");
                int c = wc6.c();
                if (c <= 0) {
                    sb.append(fg6.M0(2131748620, null));
                } else if (c >= 100) {
                    sb.append(fg6.M0(2131748619, null));
                } else {
                    sb.append(fg6.a0(null, null, 2131754844, Integer.valueOf(Math.round(c))));
                }
                accessibilityEvent.setContentDescription(sb);
                ((cd6) this.e).setContentDescription(sb);
                break;
            default:
                super.onPopulateAccessibilityEvent(view, accessibilityEvent);
                break;
        }
    }
}
