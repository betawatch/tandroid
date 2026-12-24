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

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class bh4 extends hj0 {
    public final ArrayList d;
    public final Bitmap e;
    public final boolean f;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:6:0x01dd  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public bh4(int i, h8c h8cVar, Context context) {
        super(context, h8cVar);
        SparseIntArray sparseIntArray;
        ArrayList arrayList = new ArrayList();
        this.d = arrayList;
        this.f = i;
        ArrayList arrayList2 = new ArrayList();
        pq7 v1 = pq7.v1(hwc.w0);
        if (i == 0) {
            arrayList2.add(new zg4(R.drawable.msg_stories_order, 20, xo6.M0(2131746502, null), xo6.M0(2131746501, null)));
            arrayList2.add(new zg4(R.drawable.msg_stories_stealth, 15, xo6.M0(2131746496, null), xo6.M0(2131746495, null)));
            arrayList2.add(new zg4(R.drawable.menu_quality_hd, 25, xo6.M0(2131746500, null), xo6.M0(2131746499, null)));
            arrayList2.add(new zg4(R.drawable.msg_stories_views, 16, xo6.M0(2131746494, null), xo6.M0(2131746493, null)));
            arrayList2.add(new zg4(R.drawable.msg_stories_timer, 17, xo6.M0(2131746506, null), xo6.M0(2131746505, null)));
            arrayList2.add(new zg4(R.drawable.msg_stories_save, 18, xo6.M0(2131746498, null), xo6.M0(2131746497, null)));
            arrayList2.add(new zg4(R.drawable.msg_stories_caption, 21, xo6.M0(2131746508, null), xo6.M0(2131746507, null)));
            arrayList2.add(new zg4(R.drawable.msg_stories_link, 19, xo6.M0(2131746504, null), xo6.M0(2131746503, null)));
        } else if (i == 1) {
            sparseIntArray = v1.K0;
            arrayList2.add(new zg4(R.drawable.menu_premium_location, 29, xo6.M0(2131746616, null), xo6.M0(2131746615, null)));
            arrayList2.add(new zg4(R.drawable.menu_premium_clock, 30, xo6.M0(2131746614, null), xo6.M0(2131746613, null)));
            arrayList2.add(new zg4(R.drawable.menu_quickreply, 31, xo6.M0(2131746612, null), xo6.M0(2131746611, null)));
            arrayList2.add(new zg4(R.drawable.menu_feature_status, 32, xo6.M0(2131746620, null), xo6.M0(2131746619, null)));
            arrayList2.add(new zg4(R.drawable.menu_premium_away, 33, xo6.M0(2131746627, null), xo6.M0(2131746626, null)));
            arrayList2.add(new zg4(R.drawable.menu_premium_chatbot, 34, xo6.M0(2131746622, null), xo6.M0(2131746621, null)));
            arrayList2.add(new zg4(R.drawable.menu_feature_intro, 36, xo6.M0(2131746618, null), xo6.M0(2131746617, null)));
            arrayList2.add(new zg4(R.drawable.menu_premium_chatlink, 37, xo6.M0(2131746625, null), xo6.M0(2131746624, null)));
            if (sparseIntArray != null) {
                Collections.sort(arrayList2, new i21(sparseIntArray, (byte) 5));
            }
            arrayList.add(new zg4(0));
            arrayList.addAll(arrayList2);
            arrayList.add(new zg4(2));
            Bitmap createBitmap = Bitmap.createBitmap(arrayList.size(), 1, Bitmap.Config.ARGB_8888);
            this.e = createBitmap;
            Canvas canvas = new Canvas(createBitmap);
            Paint paint = new Paint();
            paint.setShader(new LinearGradient(0.0f, 0.0f, createBitmap.getWidth(), 0.0f, new int[]{l8c.v0(null, l8c.uk, false), l8c.v0(null, l8c.vk, false), l8c.v0(null, l8c.wk, false), l8c.v0(null, l8c.xk, false)}, (float[]) null, Shader.TileMode.CLAMP));
            canvas.drawRect(0.0f, 0.0f, createBitmap.getWidth(), createBitmap.getHeight(), paint);
        }
        sparseIntArray = null;
        if (sparseIntArray != null) {
        }
        arrayList.add(new zg4(0));
        arrayList.addAll(arrayList2);
        arrayList.add(new zg4(2));
        Bitmap createBitmap2 = Bitmap.createBitmap(arrayList.size(), 1, Bitmap.Config.ARGB_8888);
        this.e = createBitmap2;
        Canvas canvas2 = new Canvas(createBitmap2);
        Paint paint2 = new Paint();
        paint2.setShader(new LinearGradient(0.0f, 0.0f, createBitmap2.getWidth(), 0.0f, new int[]{l8c.v0(null, l8c.uk, false), l8c.v0(null, l8c.vk, false), l8c.v0(null, l8c.wk, false), l8c.v0(null, l8c.xk, false)}, (float[]) null, Shader.TileMode.CLAMP));
        canvas2.drawRect(0.0f, 0.0f, createBitmap2.getWidth(), createBitmap2.getHeight(), paint2);
    }
}
