package org.telegram.ui.Components;

import android.animation.ObjectAnimator;
import android.content.Context;
import android.text.Layout;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.text.TextUtils;
import android.util.TypedValue;
import j$.util.Objects;
import java.util.ArrayList;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public class AnimatedPhoneNumberEditText extends th5 {
    public static final /* synthetic */ int f2 = 0;
    public final ArrayList T1;
    public final ArrayList U1;
    public final TextPaint V1;
    public ObjectAnimator W1;
    public float X1;
    public String Y1;
    public final ho Z1;
    public final ArrayList a2;
    public final ArrayList b2;
    public Boolean c2;
    public String d2;
    public xa7 e2;

    public AnimatedPhoneNumberEditText(Context context) {
        super(context);
        this.T1 = new ArrayList();
        this.U1 = new ArrayList();
        this.V1 = new TextPaint(1);
        this.Y1 = "";
        this.Z1 = new ho(this, (byte) 0);
        this.a2 = new ArrayList();
        this.b2 = new ArrayList();
    }

    @Override // th5
    public final void B(int i) {
        ArrayList arrayList = this.a2;
        if (i < arrayList.size()) {
            this.Q1.setAlpha((int) (((Float) arrayList.get(i)).floatValue() * 255.0f));
        }
    }

    public final /* synthetic */ void C(String str, boolean z) {
        this.a2.clear();
        ArrayList arrayList = this.b2;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((eoa) obj).d();
        }
        if (z) {
            return;
        }
        super.setHintText(str);
    }

    @Override // th5
    public String getHintText() {
        return this.d2;
    }

    public float getProgress() {
        return this.X1;
    }

    @Override // th5
    public void setHintText(String str) {
        boolean isEmpty;
        float f;
        boolean isEmpty2 = TextUtils.isEmpty(str);
        boolean z = !isEmpty2;
        Boolean bool = this.c2;
        ArrayList arrayList = this.a2;
        ArrayList arrayList2 = this.b2;
        if (bool == null || bool.booleanValue() != z) {
            arrayList.clear();
            int size = arrayList2.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList2.get(i);
                i++;
                ((eoa) obj).d();
            }
            arrayList2.clear();
            this.c2 = Boolean.valueOf(z);
            isEmpty = TextUtils.isEmpty(getText());
        } else {
            isEmpty = false;
        }
        String str2 = !isEmpty2 ? str : this.d2;
        if (str2 == null) {
            str2 = "";
        }
        this.d2 = str;
        if (!isEmpty2 || !isEmpty) {
            super.setHintText(str);
        }
        if (isEmpty) {
            int length = str2.length();
            xa7 xa7Var = new xa7((Object) this, z, (Object) str, (byte) 5);
            Runnable runnable = this.e2;
            if (runnable != null) {
                removeCallbacks(runnable);
            }
            for (int i2 = 0; i2 < length; i2++) {
                float f3 = 0.0f;
                if (isEmpty2) {
                    f = 1.0f;
                } else {
                    f = 0.0f;
                    f3 = 1.0f;
                }
                eoa eoaVar = new eoa(Integer.valueOf(i2), this.Z1);
                float f4 = f3 * 100.0f;
                foa foaVar = new foa(f4);
                foaVar.b(500.0f);
                foaVar.a(1.0f);
                foaVar.i = f4;
                eoaVar.m = foaVar;
                eoaVar.b = 100.0f * f;
                eoaVar.c = true;
                arrayList2.add(eoaVar);
                arrayList.add(Float.valueOf(f));
                postDelayed(new b1(eoaVar, (byte) 20), i2 * 5);
            }
            this.e2 = xa7Var;
            postDelayed(xa7Var, (length * 5) + 150);
        }
    }

    public void setNewText(String str) {
        ArrayList arrayList;
        TextPaint textPaint;
        ArrayList arrayList2 = this.U1;
        if (arrayList2 == null || (arrayList = this.T1) == null || Objects.equals(this.Y1, str)) {
            return;
        }
        ObjectAnimator objectAnimator = this.W1;
        if (objectAnimator != null) {
            objectAnimator.cancel();
            this.W1 = null;
        }
        arrayList2.clear();
        arrayList2.addAll(arrayList);
        arrayList.clear();
        int i = 0;
        boolean z = TextUtils.isEmpty(this.Y1) && !TextUtils.isEmpty(str);
        this.X1 = 0.0f;
        while (i < str.length()) {
            int i2 = i + 1;
            String substring = str.substring(i, i2);
            String substring2 = (arrayList2.isEmpty() || i >= this.Y1.length()) ? null : this.Y1.substring(i, i2);
            if (z || substring2 == null || !substring2.equals(substring)) {
                TextPaint textPaint2 = this.V1;
                if (z && substring2 == null) {
                    textPaint = textPaint2;
                    arrayList2.add(new StaticLayout("", textPaint, 0, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false));
                } else {
                    textPaint = textPaint2;
                }
                arrayList.add(new StaticLayout(substring, textPaint, (int) Math.ceil(textPaint.measureText(substring)), Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false));
            } else {
                arrayList.add((StaticLayout) arrayList2.get(i));
                arrayList2.set(i, null);
            }
            i = i2;
        }
        if (!arrayList2.isEmpty()) {
            ObjectAnimator ofFloat = ObjectAnimator.ofFloat(this, "progress", -1.0f, 0.0f);
            this.W1 = ofFloat;
            ofFloat.setDuration(150L);
            this.W1.addListener(new g0(this, (byte) 10));
            this.W1.start();
        }
        this.Y1 = str;
        invalidate();
    }

    public void setProgress(float f) {
        if (this.X1 == f) {
            return;
        }
        this.X1 = f;
        invalidate();
    }

    @Override // su3, android.widget.TextView
    public void setTextColor(int i) {
        super.setTextColor(i);
        this.V1.setColor(i);
    }

    @Override // th5, org.telegram.ui.Components.EditTextBoldCursor, android.widget.TextView
    public final void setTextSize(int i, float f) {
        super.setTextSize(i, f);
        this.V1.setTextSize(TypedValue.applyDimension(i, f, getResources().getDisplayMetrics()));
    }
}
