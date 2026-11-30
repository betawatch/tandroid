// default package

import android.content.Context;
import android.graphics.PorterDuff;
import android.os.Build;
import android.text.SpannableStringBuilder;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.beta.R;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class a62 extends t89 {
    public final Context c;
    public final boolean d;
    public boolean e;
    public boolean f;
    public final ArrayList h = new ArrayList(8);
    public int n;
    public int r;
    public boolean s;
    public final /* synthetic */ ChatAttachAlertPhotoLayout w;

    public a62(ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout, Context context, boolean z) {
        this.w = chatAttachAlertPhotoLayout;
        this.c = context;
        this.d = z;
    }

    @Override // k99
    public final boolean D(na9 na9Var) {
        return false;
    }

    @Override // t89
    public final boolean E(l99 l99Var) {
        hp6 hp6Var;
        boolean isEmpty = ChatAttachAlertPhotoLayout.u1.isEmpty();
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.w;
        return !(isEmpty && ((hp6Var = chatAttachAlertPhotoLayout.U0) == null || hp6Var.e.isEmpty())) && chatAttachAlertPhotoLayout.b.L1 && b() > 30;
    }

    @Override // t89
    public final String F(int i) {
        rp6 M = M(i);
        if (M == null) {
            int i2 = this.r;
            ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.w;
            if (i <= i2) {
                ArrayList arrayList = ChatAttachAlertPhotoLayout.u1;
                if (arrayList.isEmpty()) {
                    hp6 hp6Var = chatAttachAlertPhotoLayout.U0;
                    if (hp6Var != null) {
                        M = (rp6) hp6Var.e.get(0);
                    }
                } else {
                    M = (rp6) arrayList.get(0);
                }
            } else if (!chatAttachAlertPhotoLayout.U0.e.isEmpty()) {
                M = (rp6) b00.g(1, chatAttachAlertPhotoLayout.U0.e);
            }
        }
        if (M == null) {
            return "";
        }
        long j = M.D;
        if (Build.VERSION.SDK_INT <= 28) {
            j /= 1000;
        }
        return sc6.e0(j, true);
    }

    @Override // t89
    public final void G(l99 l99Var, float f, int[] iArr) {
        int currentActionBarHeight = a.getCurrentActionBarHeight();
        int measuredHeight = l99Var.getChildAt(0).getMeasuredHeight();
        float b = b();
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.w;
        float ceil = (((int) (Math.ceil(b / chatAttachAlertPhotoLayout.N0) * measuredHeight)) - (l99Var.getMeasuredHeight() - currentActionBarHeight)) * f;
        float f2 = measuredHeight;
        iArr[0] = ((int) (ceil / f2)) * chatAttachAlertPhotoLayout.N0;
        int paddingTop = l99Var.getPaddingTop() + ((int) (ceil % f2)) + ((int) ((1.0f - f) * currentActionBarHeight));
        iArr[1] = paddingTop;
        if (iArr[0] != 0 || paddingTop >= chatAttachAlertPhotoLayout.getListTopPadding()) {
            return;
        }
        iArr[1] = chatAttachAlertPhotoLayout.getListTopPadding() + currentActionBarHeight;
    }

    @Override // t89
    public final float H(l99 l99Var) {
        byte b = this.w.N0;
        int ceil = (int) Math.ceil(this.n / b);
        if (l99Var.getChildCount() != 0) {
            int measuredHeight = l99Var.getChildAt(0).getMeasuredHeight();
            if (RecyclerView.S(l99Var.getChildAt(0)) >= 0) {
                return Utilities.i((((r4 / b) * measuredHeight) - r1.getTop()) / ((ceil * measuredHeight) - (l99Var.getMeasuredHeight() - a.getCurrentActionBarHeight())), 1.0f, 0.0f);
            }
        }
        return 0.0f;
    }

    @Override // t89
    public final void J(l99 l99Var) {
        rp6 rp6Var;
        this.s = false;
        int childCount = l99Var.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = l99Var.getChildAt(i);
            if (childAt instanceof ba8) {
                ba8 ba8Var = (ba8) childAt;
                if (ba8Var.s && (rp6Var = ba8Var.I) != null) {
                    rp6Var.k(ba8Var.w, false);
                }
            }
            childAt.invalidate();
        }
    }

    @Override // t89
    public final void K() {
        this.s = true;
    }

    public final v89 L() {
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.w;
        ba8 ba8Var = new ba8(this.c, chatAttachAlertPhotoLayout.a);
        if (this == chatAttachAlertPhotoLayout.H) {
            ba8Var.setOutlineProvider(new dl0(this, (byte) 5));
            ba8Var.setClipToOutline(true);
        }
        ba8Var.setFastScrollDelegate(new td1((Object) this, (byte) 18));
        ba8Var.setDelegate(new i01((Object) this, (Object) ba8Var, (byte) 26));
        return new v89(ba8Var);
    }

    public final rp6 M(int i) {
        boolean z = this.f;
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.w;
        if (z && i > chatAttachAlertPhotoLayout.N0) {
            i--;
        }
        if (this.d && chatAttachAlertPhotoLayout.U0 == chatAttachAlertPhotoLayout.V0) {
            i--;
        }
        boolean z2 = ChatAttachAlertPhotoLayout.t1;
        return chatAttachAlertPhotoLayout.c0(i);
    }

    @Override // r99
    public final int b() {
        int i = 0;
        this.e = false;
        this.f = false;
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.w;
        a62 a62Var = chatAttachAlertPhotoLayout.H;
        if (!chatAttachAlertPhotoLayout.w0) {
            return 1;
        }
        boolean z = chatAttachAlertPhotoLayout.Q0;
        if (z && this == a62Var) {
            return 2;
        }
        if (this.d && chatAttachAlertPhotoLayout.U0 == chatAttachAlertPhotoLayout.V0) {
            this.e = true;
            i = 1;
        }
        if (chatAttachAlertPhotoLayout.h1) {
            i++;
        }
        if (z && this == a62Var) {
            i++;
        }
        this.r = i;
        if (!z) {
            i += ChatAttachAlertPhotoLayout.u1.size();
            hp6 hp6Var = chatAttachAlertPhotoLayout.U0;
            if (hp6Var != null) {
                i += hp6Var.e.size();
            }
        }
        if (this.e && i > chatAttachAlertPhotoLayout.N0 && !chatAttachAlertPhotoLayout.P0) {
            this.f = true;
            i++;
        }
        if (this == a62Var) {
            i++;
        }
        this.n = i;
        return i;
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x0039  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x004e A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0050 A[RETURN] */
    @Override // r99
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int d(int i) {
        int i2;
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.w;
        a62 a62Var = chatAttachAlertPhotoLayout.H;
        if (!chatAttachAlertPhotoLayout.w0) {
            return 2;
        }
        boolean z = chatAttachAlertPhotoLayout.Q0;
        if (z && this == a62Var) {
            return i == 0 ? 7 : 2;
        }
        boolean z2 = this.d;
        if (z2 && i == 0 && chatAttachAlertPhotoLayout.U0 == chatAttachAlertPhotoLayout.V0) {
            return chatAttachAlertPhotoLayout.P0 ? 8 : 1;
        }
        if (this.f) {
            byte b = chatAttachAlertPhotoLayout.N0;
            if (i == b) {
                return 5;
            }
            if (i > b) {
                i2 = i - 1;
                if (z2) {
                    i2--;
                }
                if (!chatAttachAlertPhotoLayout.h1 && i2 == 0) {
                    return 4;
                }
                if (this == a62Var || i != this.n - 1) {
                    return !z ? 3 : 0;
                }
                return 2;
            }
        }
        i2 = i;
        if (z2) {
        }
        if (!chatAttachAlertPhotoLayout.h1) {
        }
        if (this == a62Var) {
        }
        if (!z) {
        }
    }

    @Override // r99
    public final void f() {
        super.f();
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.w;
        if (this == chatAttachAlertPhotoLayout.H) {
            chatAttachAlertPhotoLayout.I.setVisibility((!(b() == 1 && !chatAttachAlertPhotoLayout.Q0 && chatAttachAlertPhotoLayout.U0 == null) && chatAttachAlertPhotoLayout.w0) ? 4 : 0);
        }
    }

    @Override // r99
    public final void t(na9 na9Var, int i) {
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.w;
        s12 s12Var = chatAttachAlertPhotoLayout.b;
        int i2 = na9Var.f;
        View view = na9Var.a;
        boolean z = this.d;
        if (i2 != 0) {
            if (i2 == 1) {
                ((v98) view).setItemSize(chatAttachAlertPhotoLayout.L0);
                return;
            }
            if (i2 != 3) {
                if (i2 == 7) {
                    ((gu4) view).setUseAnEmojiVisible(chatAttachAlertPhotoLayout.h1);
                    return;
                }
                return;
            } else {
                w98 w98Var = (w98) view;
                w98Var.setItemSize(chatAttachAlertPhotoLayout.L0);
                w98Var.setType((z && chatAttachAlertPhotoLayout.P0 && i == 0) ? 0 : 1);
                return;
            }
        }
        if (this.f && i > chatAttachAlertPhotoLayout.N0) {
            i--;
        }
        if (z && chatAttachAlertPhotoLayout.U0 == chatAttachAlertPhotoLayout.V0) {
            i--;
        }
        if (chatAttachAlertPhotoLayout.h1) {
            i--;
        }
        ba8 ba8Var = (ba8) view;
        if (this == chatAttachAlertPhotoLayout.H) {
            ba8Var.setItemSize(chatAttachAlertPhotoLayout.L0);
        } else {
            ba8Var.setIsVertical(chatAttachAlertPhotoLayout.s.o);
        }
        if (s12Var.N2 != 0 || s12Var.Q2 || s12Var.B1) {
            ba8Var.getCheckBox().setVisibility(8);
        } else {
            ba8Var.getCheckBox().setVisibility(0);
        }
        rp6 c0 = chatAttachAlertPhotoLayout.c0(i);
        if (c0 == null) {
            return;
        }
        int i3 = c0.C;
        HashMap hashMap = ChatAttachAlertPhotoLayout.v1;
        ba8Var.d(c0, hashMap.size() > 1, z && chatAttachAlertPhotoLayout.U0 == chatAttachAlertPhotoLayout.V0, i == b() - 1, s12Var != null && s12Var.c2);
        if ((s12Var.Z1 instanceof cv1) && s12Var.Q3) {
            ba8Var.b(ChatAttachAlertPhotoLayout.w1.indexOf(Integer.valueOf(i3)), hashMap.containsKey(Integer.valueOf(i3)), false);
        } else {
            ba8Var.b(-1, hashMap.containsKey(Integer.valueOf(i3)), false);
        }
        if (!chatAttachAlertPhotoLayout.x0 && c0.b) {
            ba8Var.setAlpha(0.3f);
        } else if (chatAttachAlertPhotoLayout.y0 || c0.b) {
            ba8Var.setAlpha(1.0f);
        } else {
            ba8Var.setAlpha(0.3f);
        }
        ba8Var.getImageView().setTag(Integer.valueOf(i));
        ba8Var.setTag(Integer.valueOf(i));
    }

    @Override // r99
    public final na9 x(ViewGroup viewGroup, int i) {
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.w;
        s12 s12Var = chatAttachAlertPhotoLayout.b;
        kqb kqbVar = chatAttachAlertPhotoLayout.a;
        if (i == 0) {
            ArrayList arrayList = this.h;
            if (arrayList.isEmpty()) {
                return L();
            }
            v89 v89Var = (v89) arrayList.get(0);
            arrayList.remove(0);
            return v89Var;
        }
        Context context = this.c;
        if (i == 1) {
            v98 v98Var = new v98(context);
            v98Var.setFocusable(true);
            v98Var.a = gl.M(0.0f);
            return new v89(v98Var);
        }
        byte b = 5;
        if (i == 2) {
            return new v89(new sb(b, context, this));
        }
        if (i == 4) {
            s12Var.getClass();
            return new v89(new z52(this, context));
        }
        if (i == 5) {
            return new v89(new View(context));
        }
        byte b2 = 17;
        if (i == 7) {
            gu4 gu4Var = new gu4(context, s12Var.G3);
            gu4Var.setLayoutParams(new z99(-1, gl.M(400.0f)));
            gu4Var.setGravity(17);
            gu4Var.isClickable();
            gu4Var.b.setOnClickListener(new vh3(new e52(chatAttachAlertPhotoLayout, b), (byte) 21));
            gu4Var.a.setOnClickListener(new vh3(new e52(chatAttachAlertPhotoLayout, (byte) 6), (byte) 22));
            gu4Var.c.setOnClickListener(new se3(gu4Var, new cf2(this, (byte) 18), b2));
            return new v89(gu4Var);
        }
        if (i == 8) {
            FrameLayout frameLayout = new FrameLayout(context);
            frameLayout.setLayoutParams(new z99(-1, gl.M(56.0f)));
            d51 d51Var = new d51(kqbVar, context, true);
            d51Var.setUseWrapContent(true);
            d51Var.f();
            d51Var.setPadding(gl.M(28.0f), 0, gl.M(28.0f), 0);
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("c");
            spannableStringBuilder.setSpan(new fn2(R.drawable.camera, 0), 0, 1, 33);
            spannableStringBuilder.append((CharSequence) "  ").append((CharSequence) sc6.M0(2131750434, null));
            d51Var.i(spannableStringBuilder, false, true);
            frameLayout.addView(d51Var, que.d(-2, 44.0f, 81, 10.0f, 0.0f, 10.0f, 12.0f));
            return new v89(frameLayout);
        }
        w98 w98Var = new w98(context);
        ImageView imageView = new ImageView(context);
        w98Var.a = imageView;
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView.setScaleType(scaleType);
        int i2 = pqb.aa;
        PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
        nrb.s(imageView, i2, kqbVar, mode);
        w98Var.addView(imageView, que.d(44, 44.0f, 17, 5.0f, 0.0f, 0.0f, 27.0f));
        ImageView imageView2 = new ImageView(context);
        w98Var.b = imageView2;
        imageView2.setScaleType(scaleType);
        nrb.s(imageView2, pqb.ba, kqbVar, mode);
        w98Var.addView(imageView2, que.d(44, 44.0f, 17, 5.0f, 0.0f, 0.0f, 27.0f));
        TextView textView = new TextView(context);
        w98Var.c = textView;
        nrb.X(textView, pqb.ca, kqbVar);
        textView.setTextSize(1, 12.0f);
        textView.setGravity(17);
        w98Var.addView(textView, que.d(-2, -2.0f, 17, 5.0f, 13.0f, 5.0f, 0.0f));
        w98Var.d = gl.M(80.0f);
        return new v89(w98Var);
    }

    @Override // r99
    public final void y(na9 na9Var) {
        if (na9Var.a instanceof v98) {
            this.w.R.i();
        }
    }
}
