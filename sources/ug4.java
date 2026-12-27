// default package

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.Shader;
import android.util.SparseIntArray;
import java.util.ArrayList;
import java.util.Collections;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class ug4 extends ej0 {
    public final ArrayList d;
    public final Bitmap e;
    public final boolean f;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:6:0x01dd  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public ug4(int i, krd krdVar, Context context) {
        super(context, krdVar);
        SparseIntArray sparseIntArray;
        ArrayList arrayList = new ArrayList();
        this.d = arrayList;
        this.f = i;
        ArrayList arrayList2 = new ArrayList();
        kq7 w1 = kq7.w1(mfe.w0);
        if (i == 0) {
            arrayList2.add(new sg4(R.drawable.msg_stories_order, 20, qo6.M0(2131746505, null), qo6.M0(2131746504, null)));
            arrayList2.add(new sg4(R.drawable.msg_stories_stealth, 15, qo6.M0(2131746499, null), qo6.M0(2131746498, null)));
            arrayList2.add(new sg4(R.drawable.menu_quality_hd, 25, qo6.M0(2131746503, null), qo6.M0(2131746502, null)));
            arrayList2.add(new sg4(R.drawable.msg_stories_views, 16, qo6.M0(2131746497, null), qo6.M0(2131746496, null)));
            arrayList2.add(new sg4(R.drawable.msg_stories_timer, 17, qo6.M0(2131746509, null), qo6.M0(2131746508, null)));
            arrayList2.add(new sg4(R.drawable.msg_stories_save, 18, qo6.M0(2131746501, null), qo6.M0(2131746500, null)));
            arrayList2.add(new sg4(R.drawable.msg_stories_caption, 21, qo6.M0(2131746511, null), qo6.M0(2131746510, null)));
            arrayList2.add(new sg4(R.drawable.msg_stories_link, 19, qo6.M0(2131746507, null), qo6.M0(2131746506, null)));
        } else if (i == 1) {
            sparseIntArray = w1.K0;
            arrayList2.add(new sg4(R.drawable.menu_premium_location, 29, qo6.M0(2131746619, null), qo6.M0(2131746618, null)));
            arrayList2.add(new sg4(R.drawable.menu_premium_clock, 30, qo6.M0(2131746617, null), qo6.M0(2131746616, null)));
            arrayList2.add(new sg4(R.drawable.menu_quickreply, 31, qo6.M0(2131746615, null), qo6.M0(2131746614, null)));
            arrayList2.add(new sg4(R.drawable.menu_feature_status, 32, qo6.M0(2131746623, null), qo6.M0(2131746622, null)));
            arrayList2.add(new sg4(R.drawable.menu_premium_away, 33, qo6.M0(2131746630, null), qo6.M0(2131746629, null)));
            arrayList2.add(new sg4(R.drawable.menu_premium_chatbot, 34, qo6.M0(2131746625, null), qo6.M0(2131746624, null)));
            arrayList2.add(new sg4(R.drawable.menu_feature_intro, 36, qo6.M0(2131746621, null), qo6.M0(2131746620, null)));
            arrayList2.add(new sg4(R.drawable.menu_premium_chatlink, 37, qo6.M0(2131746628, null), qo6.M0(2131746627, null)));
            if (sparseIntArray != null) {
                Collections.sort(arrayList2, new c21(sparseIntArray, (byte) 5));
            }
            arrayList.add(new sg4(0));
            arrayList.addAll(arrayList2);
            arrayList.add(new sg4(2));
            Bitmap createBitmap = Bitmap.createBitmap(arrayList.size(), 1, Bitmap.Config.ARGB_8888);
            this.e = createBitmap;
            Canvas canvas = new Canvas(createBitmap);
            Paint paint = new Paint();
            paint.setShader(new LinearGradient(0.0f, 0.0f, createBitmap.getWidth(), 0.0f, new int[]{ord.v0(null, ord.uk, false), ord.v0(null, ord.vk, false), ord.v0(null, ord.wk, false), ord.v0(null, ord.xk, false)}, (float[]) null, Shader.TileMode.CLAMP));
            canvas.drawRect(0.0f, 0.0f, createBitmap.getWidth(), createBitmap.getHeight(), paint);
        }
        sparseIntArray = null;
        if (sparseIntArray != null) {
        }
        arrayList.add(new sg4(0));
        arrayList.addAll(arrayList2);
        arrayList.add(new sg4(2));
        Bitmap createBitmap2 = Bitmap.createBitmap(arrayList.size(), 1, Bitmap.Config.ARGB_8888);
        this.e = createBitmap2;
        Canvas canvas2 = new Canvas(createBitmap2);
        Paint paint2 = new Paint();
        paint2.setShader(new LinearGradient(0.0f, 0.0f, createBitmap2.getWidth(), 0.0f, new int[]{ord.v0(null, ord.uk, false), ord.v0(null, ord.vk, false), ord.v0(null, ord.wk, false), ord.v0(null, ord.xk, false)}, (float[]) null, Shader.TileMode.CLAMP));
        canvas2.drawRect(0.0f, 0.0f, createBitmap2.getWidth(), createBitmap2.getHeight(), paint2);
    }
}
