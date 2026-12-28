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

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class bd4 extends li0 {
    public final ArrayList d;
    public final Bitmap e;
    public final boolean f;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:6:0x01dd  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public bd4(int i, wie wieVar, Context context) {
        super(context, wieVar);
        SparseIntArray sparseIntArray;
        ArrayList arrayList = new ArrayList();
        this.d = arrayList;
        this.f = i;
        ArrayList arrayList2 = new ArrayList();
        gj7 w1 = gj7.w1(b6f.w0);
        if (i == 0) {
            arrayList2.add(new zc4(R.drawable.msg_stories_order, 20, ki6.M0(2131746505, null), ki6.M0(2131746504, null)));
            arrayList2.add(new zc4(R.drawable.msg_stories_stealth, 15, ki6.M0(2131746499, null), ki6.M0(2131746498, null)));
            arrayList2.add(new zc4(R.drawable.menu_quality_hd, 25, ki6.M0(2131746503, null), ki6.M0(2131746502, null)));
            arrayList2.add(new zc4(R.drawable.msg_stories_views, 16, ki6.M0(2131746497, null), ki6.M0(2131746496, null)));
            arrayList2.add(new zc4(R.drawable.msg_stories_timer, 17, ki6.M0(2131746509, null), ki6.M0(2131746508, null)));
            arrayList2.add(new zc4(R.drawable.msg_stories_save, 18, ki6.M0(2131746501, null), ki6.M0(2131746500, null)));
            arrayList2.add(new zc4(R.drawable.msg_stories_caption, 21, ki6.M0(2131746511, null), ki6.M0(2131746510, null)));
            arrayList2.add(new zc4(R.drawable.msg_stories_link, 19, ki6.M0(2131746507, null), ki6.M0(2131746506, null)));
        } else if (i == 1) {
            sparseIntArray = w1.K0;
            arrayList2.add(new zc4(R.drawable.menu_premium_location, 29, ki6.M0(2131746619, null), ki6.M0(2131746618, null)));
            arrayList2.add(new zc4(R.drawable.menu_premium_clock, 30, ki6.M0(2131746617, null), ki6.M0(2131746616, null)));
            arrayList2.add(new zc4(R.drawable.menu_quickreply, 31, ki6.M0(2131746615, null), ki6.M0(2131746614, null)));
            arrayList2.add(new zc4(R.drawable.menu_feature_status, 32, ki6.M0(2131746623, null), ki6.M0(2131746622, null)));
            arrayList2.add(new zc4(R.drawable.menu_premium_away, 33, ki6.M0(2131746630, null), ki6.M0(2131746629, null)));
            arrayList2.add(new zc4(R.drawable.menu_premium_chatbot, 34, ki6.M0(2131746625, null), ki6.M0(2131746624, null)));
            arrayList2.add(new zc4(R.drawable.menu_feature_intro, 36, ki6.M0(2131746621, null), ki6.M0(2131746620, null)));
            arrayList2.add(new zc4(R.drawable.menu_premium_chatlink, 37, ki6.M0(2131746628, null), ki6.M0(2131746627, null)));
            if (sparseIntArray != null) {
                Collections.sort(arrayList2, new a11(sparseIntArray, (byte) 5));
            }
            arrayList.add(new zc4(0));
            arrayList.addAll(arrayList2);
            arrayList.add(new zc4(2));
            Bitmap createBitmap = Bitmap.createBitmap(arrayList.size(), 1, Bitmap.Config.ARGB_8888);
            this.e = createBitmap;
            Canvas canvas = new Canvas(createBitmap);
            Paint paint = new Paint();
            paint.setShader(new LinearGradient(0.0f, 0.0f, createBitmap.getWidth(), 0.0f, new int[]{aje.v0(null, aje.uk, false), aje.v0(null, aje.vk, false), aje.v0(null, aje.wk, false), aje.v0(null, aje.xk, false)}, (float[]) null, Shader.TileMode.CLAMP));
            canvas.drawRect(0.0f, 0.0f, createBitmap.getWidth(), createBitmap.getHeight(), paint);
        }
        sparseIntArray = null;
        if (sparseIntArray != null) {
        }
        arrayList.add(new zc4(0));
        arrayList.addAll(arrayList2);
        arrayList.add(new zc4(2));
        Bitmap createBitmap2 = Bitmap.createBitmap(arrayList.size(), 1, Bitmap.Config.ARGB_8888);
        this.e = createBitmap2;
        Canvas canvas2 = new Canvas(createBitmap2);
        Paint paint2 = new Paint();
        paint2.setShader(new LinearGradient(0.0f, 0.0f, createBitmap2.getWidth(), 0.0f, new int[]{aje.v0(null, aje.uk, false), aje.v0(null, aje.vk, false), aje.v0(null, aje.wk, false), aje.v0(null, aje.xk, false)}, (float[]) null, Shader.TileMode.CLAMP));
        canvas2.drawRect(0.0f, 0.0f, createBitmap2.getWidth(), createBitmap2.getHeight(), paint2);
    }
}
