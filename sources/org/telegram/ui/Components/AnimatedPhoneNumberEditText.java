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

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public class AnimatedPhoneNumberEditText extends tl5 {
    public static final /* synthetic */ int c2 = 0;
    public final ArrayList Q1;
    public final ArrayList R1;
    public final TextPaint S1;
    public ObjectAnimator T1;
    public float U1;
    public String V1;
    public final sn W1;
    public final ArrayList X1;
    public final ArrayList Y1;
    public Boolean Z1;
    public String a2;
    public bg7 b2;

    public AnimatedPhoneNumberEditText(Context context) {
        super(context);
        this.Q1 = new ArrayList();
        this.R1 = new ArrayList();
        this.S1 = new TextPaint(1);
        this.V1 = "";
        this.W1 = new sn(this, (byte) 0);
        this.X1 = new ArrayList();
        this.Y1 = new ArrayList();
    }

    @Override // tl5
    public final void B(int i) {
        ArrayList arrayList = this.X1;
        if (i < arrayList.size()) {
            this.N1.setAlpha((int) (((Float) arrayList.get(i)).floatValue() * 255.0f));
        }
    }

    public final /* synthetic */ void C(String str, boolean z) {
        this.X1.clear();
        ArrayList arrayList = this.Y1;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((fya) obj).d();
        }
        if (z) {
            return;
        }
        super.setHintText(str);
    }

    @Override // tl5
    public String getHintText() {
        return this.a2;
    }

    public float getProgress() {
        return this.U1;
    }

    @Override // tl5
    public void setHintText(String str) {
        boolean isEmpty;
        float f;
        boolean isEmpty2 = TextUtils.isEmpty(str);
        boolean z = !isEmpty2;
        Boolean bool = this.Z1;
        ArrayList arrayList = this.X1;
        ArrayList arrayList2 = this.Y1;
        if (bool == null || bool.booleanValue() != z) {
            arrayList.clear();
            int size = arrayList2.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList2.get(i);
                i++;
                ((fya) obj).d();
            }
            arrayList2.clear();
            this.Z1 = Boolean.valueOf(z);
            isEmpty = TextUtils.isEmpty(getText());
        } else {
            isEmpty = false;
        }
        String str2 = !isEmpty2 ? str : this.a2;
        if (str2 == null) {
            str2 = "";
        }
        this.a2 = str;
        if (!isEmpty2 || !isEmpty) {
            super.setHintText(str);
        }
        if (isEmpty) {
            int length = str2.length();
            bg7 bg7Var = new bg7((Object) this, z, (Object) str, (byte) 5);
            Runnable runnable = this.b2;
            if (runnable != null) {
                removeCallbacks(runnable);
            }
            for (int i2 = 0; i2 < length; i2++) {
                float f2 = 0.0f;
                if (isEmpty2) {
                    f = 1.0f;
                } else {
                    f = 0.0f;
                    f2 = 1.0f;
                }
                fya fyaVar = new fya(Integer.valueOf(i2), this.W1);
                float f3 = f2 * 100.0f;
                gya gyaVar = new gya(f3);
                gyaVar.b(500.0f);
                gyaVar.a(1.0f);
                gyaVar.i = f3;
                fyaVar.m = gyaVar;
                fyaVar.b = 100.0f * f;
                fyaVar.c = true;
                arrayList2.add(fyaVar);
                arrayList.add(Float.valueOf(f));
                postDelayed(new c1(fyaVar, (byte) 18), i2 * 5);
            }
            this.b2 = bg7Var;
            postDelayed(bg7Var, (length * 5) + 150);
        }
    }

    public void setNewText(String str) {
        ArrayList arrayList;
        TextPaint textPaint;
        ArrayList arrayList2 = this.R1;
        if (arrayList2 == null || (arrayList = this.Q1) == null || Objects.equals(this.V1, str)) {
            return;
        }
        ObjectAnimator objectAnimator = this.T1;
        if (objectAnimator != null) {
            objectAnimator.cancel();
            this.T1 = null;
        }
        arrayList2.clear();
        arrayList2.addAll(arrayList);
        arrayList.clear();
        int i = 0;
        boolean z = TextUtils.isEmpty(this.V1) && !TextUtils.isEmpty(str);
        this.U1 = 0.0f;
        while (i < str.length()) {
            int i2 = i + 1;
            String substring = str.substring(i, i2);
            String substring2 = (arrayList2.isEmpty() || i >= this.V1.length()) ? null : this.V1.substring(i, i2);
            if (z || substring2 == null || !substring2.equals(substring)) {
                TextPaint textPaint2 = this.S1;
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
            this.T1 = ofFloat;
            ofFloat.setDuration(150L);
            this.T1.addListener(new h0(this, (byte) 8));
            this.T1.start();
        }
        this.V1 = str;
        invalidate();
    }

    public void setProgress(float f) {
        if (this.U1 == f) {
            return;
        }
        this.U1 = f;
        invalidate();
    }

    @Override // ow3, android.widget.TextView
    public void setTextColor(int i) {
        super.setTextColor(i);
        this.S1.setColor(i);
    }

    @Override // tl5, org.telegram.ui.Components.EditTextBoldCursor, android.widget.TextView
    public final void setTextSize(int i, float f) {
        super.setTextSize(i, f);
        this.S1.setTextSize(TypedValue.applyDimension(i, f, getResources().getDisplayMetrics()));
    }
}
