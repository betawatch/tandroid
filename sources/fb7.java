// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.Shader;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class fb7 extends View {
    public final /* synthetic */ byte a = 0;
    public int b;
    public final Object c;
    public Object d;
    public final Object e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fb7(yba ybaVar, Context context) {
        super(context);
        this.e = ybaVar;
        this.c = new Paint(1);
        this.b = yle.u0(yle.b5, ybaVar.K0);
        this.d = new LinearGradient(0.0f, 0.0f, 0.0f, nm.M(68.0f), new int[]{yle.q1(0.0f, this.b), this.b}, new float[]{0.0f, 0.2f}, Shader.TileMode.CLAMP);
    }

    public final void a() {
        yv6 yv6Var = (yv6) this.e;
        int i = this.b;
        ArrayList arrayList = (ArrayList) this.c;
        if (arrayList.isEmpty() && getVisibility() != 8) {
            ex7.f(i).e.remove(yv6Var);
            ex7.f(i).d(yv6Var);
        } else {
            if (arrayList.isEmpty() || getVisibility() == 0) {
                return;
            }
            ex7.f(i).e.remove(yv6Var);
            setVisibility(0);
        }
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        byte b = this.a;
        Object obj = this.c;
        switch (b) {
            case 0:
                ArrayList arrayList = (ArrayList) obj;
                if (!arrayList.isEmpty()) {
                    for (int i = 0; i < arrayList.size(); i++) {
                        ((eb7) arrayList.get(i)).a(canvas);
                    }
                    break;
                }
                break;
            default:
                Paint paint = (Paint) obj;
                int u0 = yle.u0(yle.b5, ((yba) this.e).K0);
                if (u0 != this.b) {
                    this.b = u0;
                    this.d = new LinearGradient(0.0f, 0.0f, 0.0f, nm.M(68.0f), new int[]{yle.q1(0.0f, u0), u0}, new float[]{0.0f, 0.2f}, Shader.TileMode.CLAMP);
                }
                paint.setShader((LinearGradient) this.d);
                canvas.drawRect(0.0f, 0.0f, getWidth(), getHeight(), paint);
                break;
        }
    }

    public fb7(ViewGroup viewGroup, int i) {
        super(viewGroup.getContext());
        this.c = new ArrayList();
        this.e = new yv6(this, (byte) 9);
        this.d = viewGroup;
        this.b = i;
    }
}
