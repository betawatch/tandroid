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
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class p52 extends i79 {
    public final Context c;
    public final boolean d;
    public boolean e;
    public boolean f;
    public int n;
    public int r;
    public int s;
    public boolean w;
    public final /* synthetic */ ChatAttachAlertPhotoLayout y;
    public final ArrayList h = new ArrayList(8);
    public final tm0 x = new tm0(this, 5);

    public p52(ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout, Context context, boolean z) {
        this.y = chatAttachAlertPhotoLayout;
        this.c = context;
        this.d = z;
    }

    @Override // z79
    public final boolean D(z89 z89Var) {
        return false;
    }

    @Override // i79
    public final boolean E(a89 a89Var) {
        cu4 cu4Var;
        boolean z = ChatAttachAlertPhotoLayout.T1;
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.y;
        if (chatAttachAlertPhotoLayout.C0()) {
            return false;
        }
        return (!ChatAttachAlertPhotoLayout.U1.isEmpty() || ((cu4Var = chatAttachAlertPhotoLayout.o1) != null && cu4Var.e.length > 0)) && chatAttachAlertPhotoLayout.d.V0 && b() > 30;
    }

    @Override // i79
    public final String F(int i) {
        vp6 N = N(i);
        if (N == null) {
            int i2 = this.r;
            ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.y;
            if (i <= i2) {
                ArrayList arrayList = ChatAttachAlertPhotoLayout.U1;
                if (arrayList.isEmpty()) {
                    cu4 cu4Var = chatAttachAlertPhotoLayout.o1;
                    if (cu4Var != null) {
                        fu4[] fu4VarArr = cu4Var.e;
                        if (fu4VarArr.length > 0) {
                            N = ChatAttachAlertPhotoLayout.Y1.b0(fu4VarArr[0]);
                        }
                    }
                } else {
                    N = (vp6) arrayList.get(0);
                }
            } else {
                cu4 cu4Var2 = chatAttachAlertPhotoLayout.o1;
                if (cu4Var2 != null) {
                    fu4[] fu4VarArr2 = cu4Var2.e;
                    if (fu4VarArr2.length > 0) {
                        N = ChatAttachAlertPhotoLayout.Y1.b0(fu4VarArr2[fu4VarArr2.length - 1]);
                    }
                }
            }
        }
        if (N == null) {
            return "";
        }
        long j = N.D;
        if (Build.VERSION.SDK_INT <= 28) {
            j /= 1000;
        }
        return md6.e0(j, true);
    }

    @Override // i79
    public final void G(a89 a89Var, float f, int[] iArr) {
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.y;
        int N0 = chatAttachAlertPhotoLayout.d.N0();
        float ceil = (((int) (Math.ceil(b() / chatAttachAlertPhotoLayout.a1) * r2)) - (a89Var.getMeasuredHeight() - N0)) * f;
        float f2 = chatAttachAlertPhotoLayout.Z0 + chatAttachAlertPhotoLayout.b1.b;
        iArr[0] = ((int) (ceil / f2)) * chatAttachAlertPhotoLayout.a1;
        int paddingTop = a89Var.getPaddingTop() + ((int) (ceil % f2)) + ((int) ((1.0f - f) * N0));
        iArr[1] = paddingTop;
        if (iArr[0] != 0 || paddingTop >= chatAttachAlertPhotoLayout.getListTopPadding()) {
            return;
        }
        iArr[1] = chatAttachAlertPhotoLayout.getListTopPadding() + N0;
    }

    @Override // i79
    public final float H(a89 a89Var) {
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.y;
        int i = chatAttachAlertPhotoLayout.a1;
        int ceil = (int) Math.ceil(this.n / i);
        if (a89Var.getChildCount() != 0) {
            int i2 = chatAttachAlertPhotoLayout.Z0 + chatAttachAlertPhotoLayout.b1.b;
            if (RecyclerView.U(a89Var.getChildAt(0)) >= 0) {
                return Utilities.i((((r5 / i) * i2) - r4.getTop()) / ((ceil * i2) - (a89Var.getMeasuredHeight() - chatAttachAlertPhotoLayout.d.N0())), 1.0f, 0.0f);
            }
        }
        return 0.0f;
    }

    @Override // i79
    public final void J(a89 a89Var) {
        vp6 vp6Var;
        this.w = false;
        int childCount = a89Var.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = a89Var.getChildAt(i);
            if (childAt instanceof qa8) {
                qa8 qa8Var = (qa8) childAt;
                if (qa8Var.s && (vp6Var = qa8Var.N) != null) {
                    vp6Var.j(qa8Var.w, false);
                }
            }
            childAt.invalidate();
        }
    }

    @Override // i79
    public final void K() {
        this.w = true;
    }

    public final void L(qa8 qa8Var, int i) {
        int O = O(i);
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.y;
        if (this != chatAttachAlertPhotoLayout.V || chatAttachAlertPhotoLayout.C0() || (O != 0 && O != chatAttachAlertPhotoLayout.a1 - 1)) {
            qa8Var.setClipToOutline(false);
            qa8Var.setOutlineProvider(null);
        } else {
            qa8Var.setOutlineProvider(this.x);
            qa8Var.setClipToOutline(true);
            qa8Var.invalidateOutline();
        }
    }

    public final k79 M() {
        qa8 qa8Var = new qa8(this.c, this.y.c);
        qa8Var.setFastScrollDelegate(new rc1((Object) this, (byte) 19));
        qa8Var.setDelegate(new j11((Object) this, (Object) qa8Var, (byte) 26));
        return new k79(qa8Var);
    }

    public final vp6 N(int i) {
        boolean z = this.f;
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.y;
        if (z && i > chatAttachAlertPhotoLayout.a1) {
            i--;
        }
        if (this.d && chatAttachAlertPhotoLayout.o1 == chatAttachAlertPhotoLayout.p1) {
            i--;
        }
        boolean z2 = ChatAttachAlertPhotoLayout.T1;
        return chatAttachAlertPhotoLayout.x0(i);
    }

    public final int O(int i) {
        boolean z = this.d;
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.y;
        if (z && chatAttachAlertPhotoLayout.o1 == chatAttachAlertPhotoLayout.p1 && !chatAttachAlertPhotoLayout.j1) {
            i++;
        }
        return chatAttachAlertPhotoLayout.E1 ? i + 1 : i;
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x0062  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0068 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object[] P() {
        Object obj;
        int b = b();
        Object[] objArr = new Object[b];
        int i = 0;
        while (i < b) {
            int d = d(i);
            if (d == 0) {
                boolean z = this.f;
                ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.y;
                int i2 = (!z || i <= chatAttachAlertPhotoLayout.a1) ? i : i - 1;
                if (this.d && chatAttachAlertPhotoLayout.o1 == chatAttachAlertPhotoLayout.p1) {
                    i2--;
                }
                if (chatAttachAlertPhotoLayout.E1) {
                    i2--;
                }
                if (i2 >= 0) {
                    ArrayList arrayList = ChatAttachAlertPhotoLayout.U1;
                    if (i2 < arrayList.size()) {
                        obj = arrayList.get(i2);
                        if (obj == null) {
                            obj = Integer.valueOf((-1) - d);
                        }
                        objArr[i] = obj;
                        i++;
                    }
                }
                if (chatAttachAlertPhotoLayout.o1 != null) {
                    ArrayList arrayList2 = ChatAttachAlertPhotoLayout.U1;
                    if (i2 >= arrayList2.size()) {
                        int size = i2 - arrayList2.size();
                        Object[] objArr2 = chatAttachAlertPhotoLayout.o1.e;
                        if (size < objArr2.length) {
                            obj = objArr2[i2 - arrayList2.size()];
                            if (obj == null) {
                            }
                            objArr[i] = obj;
                            i++;
                        }
                    }
                }
            }
            obj = null;
            if (obj == null) {
            }
            objArr[i] = obj;
            i++;
        }
        return objArr;
    }

    public final int Q(int i) {
        boolean z = this.f;
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.y;
        if (z && i > chatAttachAlertPhotoLayout.a1) {
            i--;
        }
        if (this.d && chatAttachAlertPhotoLayout.o1 == chatAttachAlertPhotoLayout.p1) {
            i--;
        }
        return chatAttachAlertPhotoLayout.E1 ? i - 1 : i;
    }

    @Override // d89
    public final int b() {
        int i = 0;
        this.e = false;
        this.f = false;
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.y;
        p52 p52Var = chatAttachAlertPhotoLayout.V;
        if (!chatAttachAlertPhotoLayout.K0) {
            return 1;
        }
        boolean z = chatAttachAlertPhotoLayout.k1;
        if (z && this == p52Var) {
            return 2;
        }
        if (this.d && chatAttachAlertPhotoLayout.o1 == chatAttachAlertPhotoLayout.p1) {
            this.e = true;
            i = 1;
        }
        if (chatAttachAlertPhotoLayout.E1) {
            i++;
        }
        if (z && this == p52Var) {
            i++;
        }
        this.r = i;
        if (!z) {
            i += ChatAttachAlertPhotoLayout.U1.size();
            cu4 cu4Var = chatAttachAlertPhotoLayout.o1;
            if (cu4Var != null) {
                i += cu4Var.e.length;
            }
        }
        this.s = i;
        if (this.e && i > chatAttachAlertPhotoLayout.a1 && !chatAttachAlertPhotoLayout.j1) {
            this.f = true;
            i++;
        }
        if (this == p52Var) {
            i++;
        }
        this.n = i;
        return i;
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x0039  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x004e A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0050 A[RETURN] */
    @Override // d89
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int d(int i) {
        int i2;
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.y;
        p52 p52Var = chatAttachAlertPhotoLayout.V;
        if (!chatAttachAlertPhotoLayout.K0) {
            return 2;
        }
        boolean z = chatAttachAlertPhotoLayout.k1;
        if (z && this == p52Var) {
            return i == 0 ? 7 : 2;
        }
        boolean z2 = this.d;
        if (z2 && i == 0 && chatAttachAlertPhotoLayout.o1 == chatAttachAlertPhotoLayout.p1) {
            return chatAttachAlertPhotoLayout.j1 ? 8 : 1;
        }
        if (this.f) {
            int i3 = chatAttachAlertPhotoLayout.a1;
            if (i == i3) {
                return 5;
            }
            if (i > i3) {
                i2 = i - 1;
                if (z2) {
                    i2--;
                }
                if (!chatAttachAlertPhotoLayout.E1 && i2 == 0) {
                    return 4;
                }
                if (this == p52Var || i != this.n - 1) {
                    return !z ? 3 : 0;
                }
                return 2;
            }
        }
        i2 = i;
        if (z2) {
        }
        if (!chatAttachAlertPhotoLayout.E1) {
        }
        if (this == p52Var) {
        }
        if (!z) {
        }
    }

    @Override // d89
    public final void f() {
        super.f();
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.y;
        if (this == chatAttachAlertPhotoLayout.V) {
            chatAttachAlertPhotoLayout.W.setVisibility((!(b() == 1 && !chatAttachAlertPhotoLayout.k1 && chatAttachAlertPhotoLayout.o1 == null) && chatAttachAlertPhotoLayout.K0) ? 4 : 0);
        }
    }

    @Override // d89
    public final void t(z89 z89Var, int i) {
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.y;
        f12 f12Var = chatAttachAlertPhotoLayout.d;
        int i2 = z89Var.f;
        View view = z89Var.a;
        boolean z = this.d;
        if (i2 != 0) {
            if (i2 == 1) {
                ((ka8) view).setItemSize(chatAttachAlertPhotoLayout.Z0);
                return;
            }
            if (i2 != 3) {
                if (i2 == 7) {
                    ((eu4) view).setUseAnEmojiVisible(chatAttachAlertPhotoLayout.E1);
                    return;
                }
                return;
            } else {
                la8 la8Var = (la8) view;
                la8Var.setItemSize(chatAttachAlertPhotoLayout.Z0);
                la8Var.setType((z && chatAttachAlertPhotoLayout.j1 && i == 0) ? 0 : 1);
                return;
            }
        }
        int Q = Q(i);
        qa8 qa8Var = (qa8) view;
        if (this == chatAttachAlertPhotoLayout.V) {
            qa8Var.f();
        } else {
            qa8Var.setIsVertical(chatAttachAlertPhotoLayout.O.o);
        }
        if (f12Var.c2 != 0 || f12Var.f2 || f12Var.L0) {
            qa8Var.getCheckBox().setVisibility(8);
        } else {
            qa8Var.getCheckBox().setVisibility(0);
        }
        vp6 x0 = chatAttachAlertPhotoLayout.x0(Q);
        if (x0 == null) {
            return;
        }
        int i3 = x0.C;
        HashMap hashMap = ChatAttachAlertPhotoLayout.V1;
        qa8Var.h(x0, hashMap.size() > 1, z && chatAttachAlertPhotoLayout.o1 == chatAttachAlertPhotoLayout.p1, Q == b() - 1, f12Var != null && f12Var.r1);
        if ((f12Var.n1 instanceof ku1) && f12Var.a3) {
            qa8Var.e(ChatAttachAlertPhotoLayout.W1.indexOf(Integer.valueOf(i3)), hashMap.containsKey(Integer.valueOf(i3)), false);
        } else {
            qa8Var.e(-1, hashMap.containsKey(Integer.valueOf(i3)), false);
        }
        if (!chatAttachAlertPhotoLayout.L0 && x0.b) {
            qa8Var.setAlpha(0.3f);
        } else if (chatAttachAlertPhotoLayout.M0 || x0.b) {
            qa8Var.setAlpha(1.0f);
        } else {
            qa8Var.setAlpha(0.3f);
        }
        qa8Var.setUnderColor(f12Var.i4);
        qa8Var.getImageView().setTag(Integer.valueOf(Q));
        qa8Var.setTag(Integer.valueOf(Q));
        L(qa8Var, Q);
    }

    @Override // d89
    public final z89 x(ViewGroup viewGroup, int i) {
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.y;
        f12 f12Var = chatAttachAlertPhotoLayout.d;
        ave aveVar = chatAttachAlertPhotoLayout.c;
        if (i == 0) {
            ArrayList arrayList = this.h;
            if (arrayList.isEmpty()) {
                return M();
            }
            k79 k79Var = (k79) arrayList.get(0);
            arrayList.remove(0);
            return k79Var;
        }
        Context context = this.c;
        if (i == 1) {
            ka8 ka8Var = new ka8(context);
            ka8Var.setFocusable(true);
            ka8Var.a = pm.M(0.0f);
            return new k79(ka8Var);
        }
        byte b = 6;
        if (i == 2) {
            return new k79(new wb(b, context, this));
        }
        if (i == 4) {
            f12Var.getClass();
            return new k79(new o52(context));
        }
        if (i == 5) {
            return new k79(new View(context));
        }
        byte b2 = 17;
        if (i == 7) {
            eu4 eu4Var = new eu4(context, f12Var.Q2);
            eu4Var.setLayoutParams(new l89(-1, pm.M(400.0f)));
            eu4Var.setGravity(17);
            eu4Var.isClickable();
            eu4Var.b.setOnClickListener(new af3(new n42(chatAttachAlertPhotoLayout, (byte) 6), (byte) 24));
            eu4Var.a.setOnClickListener(new af3(new n42(chatAttachAlertPhotoLayout, (byte) 7), (byte) 25));
            eu4Var.c.setOnClickListener(new sf3(eu4Var, new fe2(this, (byte) 18), b2));
            return new k79(eu4Var);
        }
        if (i == 8) {
            FrameLayout frameLayout = new FrameLayout(context);
            boolean z = ChatAttachAlertPhotoLayout.T1;
            frameLayout.setLayoutParams(new l89(-1, pm.M(56.0f)));
            e61 e61Var = new e61(aveVar, context, true);
            e61Var.setUseWrapContent(true);
            e61Var.f();
            e61Var.setPadding(pm.M(28.0f), 0, pm.M(28.0f), 0);
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("c");
            spannableStringBuilder.setSpan(new jm2(R.drawable.camera, 0), 0, 1, 33);
            spannableStringBuilder.append((CharSequence) "  ").append((CharSequence) md6.M0(2131750361, null));
            e61Var.i(spannableStringBuilder, false, true);
            frameLayout.addView(e61Var, f2i.d(-2, 44.0f, 81, 10.0f, 0.0f, 10.0f, 12.0f));
            return new k79(frameLayout);
        }
        la8 la8Var = new la8(context);
        ImageView imageView = new ImageView(context);
        la8Var.a = imageView;
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView.setScaleType(scaleType);
        int i2 = eve.U9;
        PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
        fwe.s(imageView, i2, aveVar, mode);
        la8Var.addView(imageView, f2i.d(44, 44.0f, 17, 5.0f, 0.0f, 0.0f, 27.0f));
        ImageView imageView2 = new ImageView(context);
        la8Var.b = imageView2;
        imageView2.setScaleType(scaleType);
        fwe.s(imageView2, eve.V9, aveVar, mode);
        la8Var.addView(imageView2, f2i.d(44, 44.0f, 17, 5.0f, 0.0f, 0.0f, 27.0f));
        TextView textView = new TextView(context);
        la8Var.c = textView;
        fwe.X(textView, eve.W9, aveVar);
        textView.setTextSize(1, 12.0f);
        textView.setGravity(17);
        la8Var.addView(textView, f2i.d(-2, -2.0f, 17, 5.0f, 13.0f, 5.0f, 0.0f));
        la8Var.d = pm.M(80.0f);
        return new k79(la8Var);
    }

    @Override // d89
    public final void y(z89 z89Var) {
        if (z89Var.a instanceof ka8) {
            this.y.i0.m();
        }
    }
}
