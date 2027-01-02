// default package

import android.app.Activity;
import android.content.Context;
import android.content.res.Configuration;
import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.Shader;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class s47 extends View {
    public final /* synthetic */ byte a = 1;
    public final Object b;
    public int c;
    public Object d;
    public final Object e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s47(m1a m1aVar, Context context) {
        super(context);
        this.e = m1aVar;
        this.b = new Paint(1);
        this.c = eve.u0(eve.b5, m1aVar.K0);
        this.d = new LinearGradient(0.0f, 0.0f, 0.0f, pm.M(68.0f), new int[]{eve.q1(0.0f, this.c), this.c}, new float[]{0.0f, 0.2f}, Shader.TileMode.CLAMP);
    }

    public static String c(nb2 nb2Var) {
        n57 messageObject = nb2Var.getMessageObject();
        if (messageObject == null) {
            return null;
        }
        return messageObject.y0() + "_" + messageObject.j1();
    }

    public final void a() {
        ht6 ht6Var = (ht6) this.e;
        int i = this.c;
        ArrayList arrayList = (ArrayList) this.b;
        if (arrayList.isEmpty() && getVisibility() != 8) {
            jq7.f(i).e.remove(ht6Var);
            jq7.f(i).d(ht6Var);
        } else {
            if (arrayList.isEmpty() || getVisibility() == 0) {
                return;
            }
            jq7.f(i).e.remove(ht6Var);
            setVisibility(0);
        }
    }

    public final boolean b() {
        Iterator it = ((HashMap) this.d).entrySet().iterator();
        while (it.hasNext()) {
            if (!((v29) ((Map.Entry) it.next()).getValue()).S) {
                return true;
            }
        }
        return false;
    }

    @Override // android.view.View, android.graphics.drawable.Drawable.Callback
    public final void invalidateDrawable(Drawable drawable) {
        switch (this.a) {
            case 1:
                super.invalidateDrawable(drawable);
                if (drawable instanceof v29) {
                    invalidate();
                    break;
                }
                break;
            default:
                super.invalidateDrawable(drawable);
                break;
        }
    }

    @Override // android.view.View
    public final void onConfigurationChanged(Configuration configuration) {
        switch (this.a) {
            case 1:
                super.onConfigurationChanged(configuration);
                HashMap hashMap = (HashMap) this.d;
                Iterator it = hashMap.entrySet().iterator();
                while (it.hasNext()) {
                    ((v29) ((Map.Entry) it.next()).getValue()).e();
                }
                hashMap.clear();
                ((ArrayList) this.b).clear();
                break;
            default:
                super.onConfigurationChanged(configuration);
                break;
        }
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        byte b = this.a;
        int i = 0;
        Object obj = this.b;
        switch (b) {
            case 0:
                ArrayList arrayList = (ArrayList) obj;
                if (!arrayList.isEmpty()) {
                    while (i < arrayList.size()) {
                        ((r47) arrayList.get(i)).a(canvas);
                        i++;
                    }
                    break;
                }
                break;
            case 1:
                ArrayList arrayList2 = (ArrayList) obj;
                super.onDraw(canvas);
                HashMap hashMap = (HashMap) this.d;
                Iterator it = hashMap.entrySet().iterator();
                while (it.hasNext()) {
                    ((v29) ((Map.Entry) it.next()).getValue()).draw(canvas);
                }
                if (!arrayList2.isEmpty()) {
                    int size = arrayList2.size();
                    while (i < size) {
                        Object obj2 = arrayList2.get(i);
                        i++;
                        v29 v29Var = (v29) hashMap.remove((String) obj2);
                        if (v29Var != null) {
                            v29Var.e();
                        }
                    }
                    arrayList2.clear();
                    break;
                }
                break;
            default:
                Paint paint = (Paint) obj;
                int u0 = eve.u0(eve.b5, ((m1a) this.e).K0);
                if (u0 != this.c) {
                    this.c = u0;
                    this.d = new LinearGradient(0.0f, 0.0f, 0.0f, pm.M(68.0f), new int[]{eve.q1(0.0f, u0), u0}, new float[]{0.0f, 0.2f}, Shader.TileMode.CLAMP);
                }
                paint.setShader((LinearGradient) this.d);
                canvas.drawRect(0.0f, 0.0f, getWidth(), getHeight(), paint);
                break;
        }
    }

    @Override // android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        switch (this.a) {
            case 1:
                super.onLayout(z, i, i2, i3, i4);
                Iterator it = ((HashMap) this.d).entrySet().iterator();
                while (it.hasNext()) {
                    ((v29) ((Map.Entry) it.next()).getValue()).setBounds(0, 0, getMeasuredWidth(), getMeasuredHeight());
                }
                break;
            default:
                super.onLayout(z, i, i2, i3, i4);
                break;
        }
    }

    public s47(Activity activity) {
        super(activity);
        this.d = new HashMap();
        this.b = new ArrayList();
        this.e = new ArrayList();
        this.c = yhf.w0;
    }

    public s47(ViewGroup viewGroup, int i) {
        super(viewGroup.getContext());
        this.b = new ArrayList();
        this.e = new ht6(this, (byte) 5);
        this.d = viewGroup;
        this.c = i;
    }
}
