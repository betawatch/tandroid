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

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class e77 extends View {
    public final /* synthetic */ byte a = 1;
    public final Object b;
    public int c;
    public Object d;
    public final Object e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e77(y5a y5aVar, Context context) {
        super(context);
        this.e = y5aVar;
        this.b = new Paint(1);
        this.c = ave.u0(ave.b5, y5aVar.K0);
        this.d = new LinearGradient(0.0f, 0.0f, 0.0f, pm.M(68.0f), new int[]{ave.q1(0.0f, this.c), this.c}, new float[]{0.0f, 0.2f}, Shader.TileMode.CLAMP);
    }

    public static String c(hc2 hc2Var) {
        z77 messageObject = hc2Var.getMessageObject();
        if (messageObject == null) {
            return null;
        }
        return messageObject.y0() + "_" + messageObject.j1();
    }

    public final void a() {
        pt6 pt6Var = (pt6) this.e;
        int i = this.c;
        ArrayList arrayList = (ArrayList) this.b;
        if (arrayList.isEmpty() && getVisibility() != 8) {
            ws7.f(i).e.remove(pt6Var);
            ws7.f(i).d(pt6Var);
        } else {
            if (arrayList.isEmpty() || getVisibility() == 0) {
                return;
            }
            ws7.f(i).e.remove(pt6Var);
            setVisibility(0);
        }
    }

    public final boolean b() {
        Iterator it = ((HashMap) this.d).entrySet().iterator();
        while (it.hasNext()) {
            if (!((i69) ((Map.Entry) it.next()).getValue()).S) {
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
                if (drawable instanceof i69) {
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
                    ((i69) ((Map.Entry) it.next()).getValue()).e();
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
                        ((d77) arrayList.get(i)).a(canvas);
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
                    ((i69) ((Map.Entry) it.next()).getValue()).draw(canvas);
                }
                if (!arrayList2.isEmpty()) {
                    int size = arrayList2.size();
                    while (i < size) {
                        Object obj2 = arrayList2.get(i);
                        i++;
                        i69 i69Var = (i69) hashMap.remove((String) obj2);
                        if (i69Var != null) {
                            i69Var.e();
                        }
                    }
                    arrayList2.clear();
                    break;
                }
                break;
            default:
                Paint paint = (Paint) obj;
                int u0 = ave.u0(ave.b5, ((y5a) this.e).K0);
                if (u0 != this.c) {
                    this.c = u0;
                    this.d = new LinearGradient(0.0f, 0.0f, 0.0f, pm.M(68.0f), new int[]{ave.q1(0.0f, u0), u0}, new float[]{0.0f, 0.2f}, Shader.TileMode.CLAMP);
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
                    ((i69) ((Map.Entry) it.next()).getValue()).setBounds(0, 0, getMeasuredWidth(), getMeasuredHeight());
                }
                break;
            default:
                super.onLayout(z, i, i2, i3, i4);
                break;
        }
    }

    public e77(Activity activity) {
        super(activity);
        this.d = new HashMap();
        this.b = new ArrayList();
        this.e = new ArrayList();
        this.c = zhf.w0;
    }

    public e77(ViewGroup viewGroup, int i) {
        super(viewGroup.getContext());
        this.b = new ArrayList();
        this.e = new pt6(this, (byte) 6);
        this.d = viewGroup;
        this.c = i;
    }
}
