// default package

import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.RippleDrawable;
import android.graphics.drawable.ShapeDrawable;
import android.graphics.drawable.StateListDrawable;
import android.text.SpannedString;
import android.text.TextPaint;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.ScrollView;
import android.widget.TextView;
import java.lang.reflect.Field;
import java.util.HashMap;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.Components.AnimatedArrowDrawable;
import org.telegram.ui.Components.CheckBox;
import org.telegram.ui.Components.EditTextBoldCursor;
import org.telegram.ui.Components.GroupCreateCheckBox;
import org.telegram.ui.Components.NumberTextView;
import org.telegram.ui.Components.RadialProgressView;
import org.telegram.ui.Components.RadioButton;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class cub {
    public final View a;
    public final Paint[] b;
    public final Drawable[] c;
    public final Class[] d;
    public final int e;
    public final String f;
    public bub g;
    public int h;
    public final boolean[] i;
    public final int j;
    public final String[] k;
    public final HashMap l;
    public final HashMap m;
    public ysb n;

    public cub(View view, int i, Class[] clsArr, String[] strArr, Drawable[] drawableArr, bub bubVar, int i2) {
        this.i = new boolean[1];
        this.e = i2;
        this.b = null;
        this.c = drawableArr;
        this.a = view;
        this.j = i;
        this.d = clsArr;
        this.k = strArr;
        this.g = bubVar;
        this.l = new HashMap();
        this.m = new HashMap();
        if (view instanceof uv3) {
            this.a = ((uv3) view).getEditText();
        }
    }

    public static boolean b(int i, View view) {
        if (i < 0 || view == null) {
            return false;
        }
        Object tag = view.getTag();
        return (tag instanceof Integer) && ((Integer) tag).intValue() == i;
    }

    public final void a(Object obj, View view, int i) {
        boolean z = obj instanceof View;
        if (z) {
            ((View) obj).invalidate();
        }
        String str = this.f;
        if (str != null && (obj instanceof u69)) {
            ((u69) obj).h(i, str);
        }
        int i2 = this.j;
        if ((131072 & i2) != 0 && z) {
            obj = ((View) obj).getBackground();
        }
        if ((i2 & 1) != 0 && (obj instanceof View)) {
            View view2 = (View) obj;
            Drawable background = view2.getBackground();
            if (!(background instanceof r67)) {
                view2.setBackgroundColor(i);
                return;
            }
            r67 r67Var = (r67) background;
            r67Var.a.setColor(i);
            r67Var.b = null;
            return;
        }
        if (obj instanceof gv3) {
            if ((8388608 & i2) != 0) {
                gv3 gv3Var = (gv3) obj;
                gv3Var.setHintColor(i);
                gv3Var.setHintTextColor(i);
                return;
            } else if ((i2 & 16777216) != 0) {
                ((gv3) obj).setCursorColor(i);
                return;
            } else {
                ((gv3) obj).setTextColor(i);
                return;
            }
        }
        if (obj instanceof dra) {
            if ((i2 & 2) != 0) {
                ((dra) obj).setLinkTextColor(i);
                return;
            } else {
                ((dra) obj).setTextColor(i);
                return;
            }
        }
        if (obj instanceof TextView) {
            TextView textView = (TextView) obj;
            if ((i2 & 8) != 0) {
                Drawable[] compoundDrawables = textView.getCompoundDrawables();
                if (compoundDrawables != null) {
                    for (Drawable drawable : compoundDrawables) {
                        if (drawable != null) {
                            drawable.setColorFilter(new PorterDuffColorFilter(i, PorterDuff.Mode.MULTIPLY));
                        }
                    }
                    return;
                }
                return;
            }
            if ((i2 & 2) != 0) {
                textView.getPaint().linkColor = i;
                textView.invalidate();
                return;
            }
            if ((i2 & 33554432) == 0) {
                textView.setTextColor(i);
                return;
            }
            CharSequence text = textView.getText();
            if (text instanceof SpannedString) {
                SpannedString spannedString = (SpannedString) text;
                cdc[] cdcVarArr = (cdc[]) spannedString.getSpans(0, spannedString.length(), cdc.class);
                if (cdcVarArr == null || cdcVarArr.length <= 0) {
                    return;
                }
                for (cdc cdcVar : cdcVarArr) {
                    cdcVar.b = i;
                }
                return;
            }
            return;
        }
        if (obj instanceof ImageView) {
            ImageView imageView = (ImageView) obj;
            Drawable drawable2 = imageView.getDrawable();
            if (!(drawable2 instanceof co2)) {
                imageView.setColorFilter(new PorterDuffColorFilter(i, PorterDuff.Mode.MULTIPLY));
                return;
            }
            Drawable drawable3 = (i2 & 32) != 0 ? ((co2) drawable2).a : ((co2) drawable2).b;
            if (drawable3 != null) {
                drawable3.setColorFilter(new PorterDuffColorFilter(i, PorterDuff.Mode.MULTIPLY));
                return;
            }
            return;
        }
        if (obj instanceof ne0) {
            ne0 ne0Var = (ne0) obj;
            Drawable drawable4 = ne0Var.getImageReceiver() != null ? ne0Var.getImageReceiver().n0 : null;
            if (!(drawable4 instanceof co2)) {
                if (drawable4 != null) {
                    drawable4.setColorFilter(new PorterDuffColorFilter(i, PorterDuff.Mode.MULTIPLY));
                    return;
                }
                return;
            } else {
                Drawable drawable5 = (i2 & 32) != 0 ? ((co2) drawable4).a : ((co2) drawable4).b;
                if (drawable5 != null) {
                    drawable5.setColorFilter(new PorterDuffColorFilter(i, PorterDuff.Mode.MULTIPLY));
                    return;
                }
                return;
            }
        }
        if (obj instanceof Drawable) {
            if (obj instanceof v56) {
                if ((i2 & 32) != 0) {
                    v56.k.setColor(i);
                    return;
                } else {
                    ((v56) obj).h.setColor(i);
                    return;
                }
            }
            if (obj instanceof co2) {
                Drawable drawable6 = (i2 & 32) != 0 ? ((co2) obj).a : ((co2) obj).b;
                if (drawable6 != null) {
                    drawable6.setColorFilter(new PorterDuffColorFilter(i, PorterDuff.Mode.MULTIPLY));
                    return;
                }
                return;
            }
            if ((obj instanceof StateListDrawable) || (obj instanceof RippleDrawable)) {
                ctb.F1((Drawable) obj, i, (i2 & 65536) != 0);
                return;
            } else if (obj instanceof GradientDrawable) {
                ((GradientDrawable) obj).setColor(i);
                return;
            } else {
                ((Drawable) obj).setColorFilter(new PorterDuffColorFilter(i, PorterDuff.Mode.MULTIPLY));
                return;
            }
        }
        if (obj instanceof CheckBox) {
            if ((i2 & TLObject.FLAG_13) != 0) {
                ((CheckBox) obj).setBackgroundColor(i);
                return;
            } else {
                if ((i2 & TLObject.FLAG_14) != 0) {
                    ((CheckBox) obj).setCheckColor(i);
                    return;
                }
                return;
            }
        }
        if (obj instanceof GroupCreateCheckBox) {
            ((GroupCreateCheckBox) obj).updateColors();
            throw null;
        }
        if (obj instanceof RadioButton) {
            if ((i2 & TLObject.FLAG_13) != 0) {
                RadioButton radioButton = (RadioButton) obj;
                radioButton.setBackgroundColor(i);
                radioButton.invalidate();
                return;
            } else {
                if ((i2 & TLObject.FLAG_14) != 0) {
                    RadioButton radioButton2 = (RadioButton) obj;
                    radioButton2.setCheckedColor(i);
                    radioButton2.invalidate();
                    return;
                }
                return;
            }
        }
        if (obj instanceof TextPaint) {
            if ((i2 & 2) != 0) {
                ((TextPaint) obj).linkColor = i;
                return;
            } else {
                ((TextPaint) obj).setColor(i);
                return;
            }
        }
        if (obj instanceof r76) {
            if ((i2 & 2048) != 0) {
                ((r76) obj).setProgressColor(i);
                return;
            } else {
                ((r76) obj).setBackColor(i);
                return;
            }
        }
        if (obj instanceof RadialProgressView) {
            ((RadialProgressView) obj).setProgressColor(i);
            return;
        }
        if (obj instanceof Paint) {
            ((Paint) obj).setColor(i);
            view.invalidate();
            return;
        }
        if (obj instanceof o3a) {
            if ((i2 & 2048) != 0) {
                ((o3a) obj).setOuterColor(i);
                return;
            } else {
                ((o3a) obj).setInnerColor(i);
                return;
            }
        }
        if (obj instanceof m20) {
            if ((33554432 & i2) != 0) {
                int i3 = 0;
                while (i3 < 2) {
                    m20 m20Var = (m20) obj;
                    TextView textView2 = i3 == 0 ? m20Var.getTextView() : m20Var.getNextTextView();
                    if (textView2 != null) {
                        CharSequence text2 = textView2.getText();
                        if (text2 instanceof SpannedString) {
                            SpannedString spannedString2 = (SpannedString) text2;
                            cdc[] cdcVarArr2 = (cdc[]) spannedString2.getSpans(0, spannedString2.length(), cdc.class);
                            if (cdcVarArr2 != null && cdcVarArr2.length > 0) {
                                for (cdc cdcVar2 : cdcVarArr2) {
                                    cdcVar2.b = i;
                                }
                            }
                        }
                    }
                    i3++;
                }
                return;
            }
            if ((i2 & 4) != 0) {
                if ((i2 & 262144) == 0 || b(this.e, (View) obj)) {
                    int i4 = 0;
                    while (i4 < 2) {
                        m20 m20Var2 = (m20) obj;
                        TextView textView3 = i4 == 0 ? m20Var2.getTextView() : m20Var2.getNextTextView();
                        if (textView3 != null) {
                            textView3.setTextColor(i);
                            CharSequence text3 = textView3.getText();
                            if (text3 instanceof SpannedString) {
                                SpannedString spannedString3 = (SpannedString) text3;
                                cdc[] cdcVarArr3 = (cdc[]) spannedString3.getSpans(0, spannedString3.length(), cdc.class);
                                if (cdcVarArr3 != null && cdcVarArr3.length > 0) {
                                    for (cdc cdcVar3 : cdcVarArr3) {
                                        cdcVar3.b = i;
                                    }
                                }
                            }
                        }
                        i4++;
                    }
                }
            }
        }
    }

    public final int c() {
        ysb ysbVar = this.n;
        int i = this.e;
        Integer valueOf = ysbVar != null ? Integer.valueOf(ysbVar.i(i)) : null;
        return valueOf != null ? valueOf.intValue() : ctb.w0(null, i, false);
    }

    public final void d(int i, View view) {
        Class[] clsArr;
        boolean z;
        String str;
        Field field;
        Object obj;
        if (view == null || (clsArr = this.d) == null) {
            return;
        }
        for (int i2 = 0; i2 < clsArr.length; i2++) {
            Class cls = clsArr[i2];
            if (cls != null && cls.isInstance(view)) {
                view.invalidate();
                int i3 = this.j;
                int i4 = 262144 & i3;
                String[] strArr = this.k;
                int i5 = this.e;
                if (i4 == 0 || b(i5, view)) {
                    view.invalidate();
                    if (strArr == null && (i3 & 32) != 0) {
                        Drawable background = view.getBackground();
                        if (background != null) {
                            if ((i3 & 16) == 0) {
                                if (background instanceof co2) {
                                    background = ((co2) background).b;
                                } else if ((background instanceof StateListDrawable) || (background instanceof RippleDrawable)) {
                                    ctb.F1(background, i, (i3 & 65536) != 0);
                                }
                                if (background != null) {
                                    background.setColorFilter(new PorterDuffColorFilter(i, PorterDuff.Mode.MULTIPLY));
                                }
                            } else if (background instanceof co2) {
                                Drawable drawable = ((co2) background).a;
                                if (drawable instanceof ColorDrawable) {
                                    ((ColorDrawable) drawable).setColor(i);
                                }
                            }
                        }
                    } else if ((i3 & 16) != 0) {
                        view.setBackgroundColor(i);
                    } else if ((i3 & 4) != 0) {
                        if (view instanceof TextView) {
                            ((TextView) view).setTextColor(i);
                        } else if (view instanceof m20) {
                            int i6 = 0;
                            while (i6 < 2) {
                                m20 m20Var = (m20) view;
                                TextView textView = i6 == 0 ? m20Var.getTextView() : m20Var.getNextTextView();
                                if (textView != null) {
                                    textView.setTextColor(i);
                                }
                                i6++;
                            }
                        }
                    } else if ((536870912 & i3) == 0) {
                        if ((i3 & TLObject.FLAG_12) != 0) {
                            view.setBackgroundDrawable(ctb.L0(false));
                        } else if ((i3 & TLObject.FLAG_28) != 0) {
                            view.setBackgroundDrawable(ctb.L0(true));
                        }
                    }
                    z = true;
                } else {
                    z = false;
                }
                if (strArr != null) {
                    if (i2 < strArr.length && (str = strArr[i2]) != null) {
                        String str2 = cls + "_" + str;
                        HashMap hashMap = this.m;
                        if (hashMap == null || !hashMap.containsKey(str2)) {
                            HashMap hashMap2 = this.l;
                            if (hashMap2 != null) {
                                try {
                                    field = (Field) hashMap2.get(str2);
                                } catch (Throwable th) {
                                    ae4.g(th, true);
                                    if (hashMap != null) {
                                        hashMap.put(str2, Boolean.TRUE);
                                    }
                                }
                            } else {
                                field = null;
                            }
                            if (field == null && (field = cls.getDeclaredField(str)) != null) {
                                field.setAccessible(true);
                                if (hashMap2 != null) {
                                    hashMap2.put(str2, field);
                                }
                            }
                            if (field != null && (obj = field.get(view)) != null && (z || !(obj instanceof View) || b(i5, (View) obj))) {
                                if (obj instanceof Integer) {
                                    field.set(view, Integer.valueOf(i));
                                } else {
                                    a(obj, view, i);
                                }
                            }
                        }
                    }
                } else if (view instanceof ag5) {
                    ((ag5) view).updateColors();
                }
            }
        }
    }

    public final void e(int i, boolean z, boolean z2) {
        Drawable[] compoundDrawables;
        int i2 = this.e;
        if (z2) {
            ctb.y1(i2, i, z);
        }
        Paint[] paintArr = this.b;
        int i3 = this.j;
        if (paintArr != null) {
            for (int i4 = 0; i4 < paintArr.length; i4++) {
                if ((i3 & 2) != 0) {
                    Paint paint = paintArr[i4];
                    if (paint instanceof TextPaint) {
                        ((TextPaint) paint).linkColor = i;
                    }
                }
                paintArr[i4].setColor(i);
            }
        }
        Drawable[] drawableArr = this.c;
        if (drawableArr != null) {
            for (Drawable drawable : drawableArr) {
                if (drawable != null) {
                    if (drawable instanceof qd0) {
                        ((qd0) drawable).a(i);
                    } else if (drawable instanceof ry9) {
                        ((ry9) drawable).b(i);
                    } else if (drawable instanceof r69) {
                        String str = this.f;
                        if (str != null) {
                            ((r69) drawable).L(i, str);
                        }
                    } else if (drawable instanceof co2) {
                        if ((i3 & 32) != 0) {
                            ((co2) drawable).a.setColorFilter(new PorterDuffColorFilter(i, PorterDuff.Mode.MULTIPLY));
                        } else {
                            ((co2) drawable).b.setColorFilter(new PorterDuffColorFilter(i, PorterDuff.Mode.MULTIPLY));
                        }
                    } else if (drawable instanceof bc0) {
                        ((bc0) drawable).g(i);
                    } else if (drawable instanceof AnimatedArrowDrawable) {
                        AnimatedArrowDrawable animatedArrowDrawable = (AnimatedArrowDrawable) drawable;
                        animatedArrowDrawable.a.setColor(i);
                        animatedArrowDrawable.invalidateSelf();
                    } else {
                        drawable.setColorFilter(new PorterDuffColorFilter(i, PorterDuff.Mode.MULTIPLY));
                    }
                }
            }
        }
        Class[] clsArr = this.d;
        View view = this.a;
        if (view != null && clsArr == null && this.k == null && ((i3 & 262144) == 0 || b(i2, view))) {
            if ((i3 & 1) != 0) {
                Drawable background = view.getBackground();
                if (background instanceof r67) {
                    r67 r67Var = (r67) background;
                    r67Var.a.setColor(i);
                    r67Var.b = null;
                } else {
                    view.setBackgroundColor(i);
                }
            }
            if ((i3 & 32) != 0) {
                if ((i3 & 2048) == 0) {
                    Drawable background2 = view.getBackground();
                    if (background2 instanceof co2) {
                        background2 = (i3 & 65536) != 0 ? ((co2) background2).a : ((co2) background2).b;
                    }
                    if (background2 != null) {
                        if ((background2 instanceof StateListDrawable) || (background2 instanceof RippleDrawable)) {
                            ctb.F1(background2, i, (i3 & 65536) != 0);
                        } else if (background2 instanceof ShapeDrawable) {
                            ((ShapeDrawable) background2).getPaint().setColor(i);
                        } else {
                            background2.setColorFilter(new PorterDuffColorFilter(i, PorterDuff.Mode.MULTIPLY));
                        }
                    }
                } else if (view instanceof EditTextBoldCursor) {
                    ((EditTextBoldCursor) view).setErrorLineColor(i);
                }
            }
        }
        if (view instanceof a) {
            if ((i3 & 64) != 0) {
                ((a) view).L(i, false);
            }
            if ((i3 & 128) != 0) {
                ((a) view).setTitleColor(i);
            }
            if ((i3 & 256) != 0) {
                ((a) view).K(i, false);
            }
            if ((i3 & 1024) != 0) {
                ((a) view).setSubtitleColor(i);
            }
            if ((2097152 & i3) != 0) {
                ((a) view).setActionModeTopColor(i);
            }
            if ((67108864 & i3) != 0) {
                ((a) view).P(i, true);
            }
            if ((134217728 & i3) != 0) {
                ((a) view).P(i, false);
            }
            if ((1073741824 & i3) != 0) {
                ((a) view).N(i, (i3 & 8) != 0, false);
            }
            if ((Integer.MIN_VALUE & i3) != 0) {
                ((a) view).M(i, false);
            }
        }
        if (view instanceof k44) {
            if ((i3 & 4) != 0) {
                ((k44) view).setTextColor(i);
            } else if ((i3 & 2048) != 0) {
                ((k44) view).setProgressBarColor(i);
            }
        }
        if (view instanceof RadialProgressView) {
            ((RadialProgressView) view).setProgressColor(i);
        } else if (view instanceof r76) {
            if ((i3 & 2048) != 0) {
                ((r76) view).setProgressColor(i);
            } else {
                ((r76) view).setBackColor(i);
            }
        } else if (view instanceof ay2) {
            ((ay2) view).updateColors();
        } else if ((view instanceof o3a) && (i3 & 2048) != 0) {
            ((o3a) view).setOuterColor(i);
        }
        if ((i3 & 4) != 0 && ((i3 & 262144) == 0 || b(i2, view))) {
            if (view instanceof TextView) {
                ((TextView) view).setTextColor(i);
            } else if (view instanceof NumberTextView) {
                ((NumberTextView) view).setTextColor(i);
            } else if (view instanceof dra) {
                ((dra) view).setTextColor(i);
            } else if (view instanceof i92) {
                ((i92) view).setTextColor(i);
            }
        }
        if ((16777216 & i3) != 0 && (view instanceof EditTextBoldCursor)) {
            ((EditTextBoldCursor) view).setCursorColor(i);
        }
        if ((8388608 & i3) != 0) {
            if (view instanceof EditTextBoldCursor) {
                if ((i3 & 2048) != 0) {
                    ((EditTextBoldCursor) view).setHeaderHintColor(i);
                } else {
                    ((EditTextBoldCursor) view).setHintColor(i);
                }
            } else if (view instanceof EditText) {
                ((EditText) view).setHintTextColor(i);
            }
        }
        if ((i3 & 8) != 0 && ((262144 & i3) == 0 || b(i2, view))) {
            if (view instanceof ImageView) {
                if ((131072 & i3) != 0) {
                    Drawable drawable2 = ((ImageView) view).getDrawable();
                    if ((drawable2 instanceof StateListDrawable) || (drawable2 instanceof RippleDrawable)) {
                        ctb.F1(drawable2, i, (65536 & i3) != 0);
                    }
                } else {
                    ((ImageView) view).setColorFilter(new PorterDuffColorFilter(i, PorterDuff.Mode.MULTIPLY));
                }
            } else if (!(view instanceof ne0)) {
                if (view instanceof dra) {
                    ((dra) view).setSideDrawablesColor(i);
                } else if ((view instanceof TextView) && (compoundDrawables = ((TextView) view).getCompoundDrawables()) != null) {
                    for (Drawable drawable3 : compoundDrawables) {
                        if (drawable3 != null) {
                            drawable3.setColorFilter(new PorterDuffColorFilter(i, PorterDuff.Mode.MULTIPLY));
                        }
                    }
                }
            }
        }
        if ((view instanceof ScrollView) && (i3 & 32768) != 0) {
            gl.v3((ScrollView) view, i);
        }
        if ((view instanceof hnc) && (i3 & 32768) != 0) {
            gl.x3((hnc) view, i);
        }
        boolean z3 = view instanceof tb9;
        if (z3) {
            tb9 tb9Var = (tb9) view;
            if ((i3 & TLObject.FLAG_12) != 0) {
                tb9Var.setListSelectorColor(Integer.valueOf(i));
            }
            if ((33554432 & i3) != 0) {
                tb9Var.D1();
            }
            if ((i3 & 32768) != 0) {
                tb9Var.setGlowColor(i);
            }
        } else if (view != null && (clsArr == null || clsArr.length == 0)) {
            if ((i3 & TLObject.FLAG_12) != 0) {
                view.setBackgroundDrawable(ctb.L0(false));
            } else if ((i3 & TLObject.FLAG_28) != 0) {
                view.setBackgroundDrawable(ctb.L0(true));
            }
        }
        if (clsArr != null) {
            if (z3) {
                tb9 tb9Var2 = (tb9) view;
                tb9Var2.getRecycledViewPool().a();
                int hiddenChildCount = tb9Var2.getHiddenChildCount();
                for (int i5 = 0; i5 < hiddenChildCount; i5++) {
                    d(i, tb9Var2.X(i5));
                }
                int cachedChildCount = tb9Var2.getCachedChildCount();
                for (int i6 = 0; i6 < cachedChildCount; i6++) {
                    d(i, tb9Var2.Q(i6));
                }
                int attachedScrapChildCount = tb9Var2.getAttachedScrapChildCount();
                for (int i7 = 0; i7 < attachedScrapChildCount; i7++) {
                    d(i, tb9Var2.P(i7));
                }
            }
            if (view instanceof ViewGroup) {
                ViewGroup viewGroup = (ViewGroup) view;
                int childCount = viewGroup.getChildCount();
                for (int i8 = 0; i8 < childCount; i8++) {
                    d(i, viewGroup.getChildAt(i8));
                }
            }
            d(i, view);
        }
        bub bubVar = this.g;
        if (bubVar != null) {
            bubVar.b();
        }
        if (view != null) {
            view.invalidate();
        }
    }

    public cub(View view, int i, Class[] clsArr, Paint paint, Drawable[] drawableArr, bub bubVar, int i2) {
        this.i = new boolean[1];
        this.e = i2;
        if (paint != null) {
            this.b = new Paint[]{paint};
        }
        this.c = drawableArr;
        this.a = view;
        this.j = i;
        this.d = clsArr;
        this.g = bubVar;
        if (view instanceof uv3) {
            this.a = ((uv3) view).getEditText();
        }
    }

    public cub(u69 u69Var, r69[] r69VarArr, String str, int i) {
        this.i = new boolean[1];
        this.e = i;
        this.f = str;
        this.c = r69VarArr;
        this.a = u69Var;
        this.j = 0;
        this.d = null;
    }

    public cub(int i, View view) {
        this.i = new boolean[1];
        this.e = i;
        this.b = null;
        this.c = null;
        this.a = view;
        this.j = 262148;
        this.d = null;
        this.g = null;
        if (view instanceof uv3) {
            this.a = ((uv3) view).getEditText();
        }
    }
}
