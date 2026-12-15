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

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class kc4 extends vh0 {
    public final ArrayList d;
    public final Bitmap e;
    public final boolean f;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:6:0x01dd  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public kc4(int i, ayb aybVar, Context context) {
        super(context, aybVar);
        SparseIntArray sparseIntArray;
        ArrayList arrayList = new ArrayList();
        this.d = arrayList;
        this.f = i;
        ArrayList arrayList2 = new ArrayList();
        mj7 s1 = mj7.s1(glc.t0);
        if (i == 0) {
            arrayList2.add(new ic4(R.drawable.msg_stories_order, 20, ii6.M0(2131746583, null), ii6.M0(2131746582, null)));
            arrayList2.add(new ic4(R.drawable.msg_stories_stealth, 15, ii6.M0(2131746577, null), ii6.M0(2131746576, null)));
            arrayList2.add(new ic4(R.drawable.menu_quality_hd, 25, ii6.M0(2131746581, null), ii6.M0(2131746580, null)));
            arrayList2.add(new ic4(R.drawable.msg_stories_views, 16, ii6.M0(2131746575, null), ii6.M0(2131746574, null)));
            arrayList2.add(new ic4(R.drawable.msg_stories_timer, 17, ii6.M0(2131746587, null), ii6.M0(2131746586, null)));
            arrayList2.add(new ic4(R.drawable.msg_stories_save, 18, ii6.M0(2131746579, null), ii6.M0(2131746578, null)));
            arrayList2.add(new ic4(R.drawable.msg_stories_caption, 21, ii6.M0(2131746589, null), ii6.M0(2131746588, null)));
            arrayList2.add(new ic4(R.drawable.msg_stories_link, 19, ii6.M0(2131746585, null), ii6.M0(2131746584, null)));
        } else if (i == 1) {
            sparseIntArray = s1.H0;
            arrayList2.add(new ic4(R.drawable.menu_premium_location, 29, ii6.M0(2131746697, null), ii6.M0(2131746696, null)));
            arrayList2.add(new ic4(R.drawable.menu_premium_clock, 30, ii6.M0(2131746695, null), ii6.M0(2131746694, null)));
            arrayList2.add(new ic4(R.drawable.menu_quickreply, 31, ii6.M0(2131746693, null), ii6.M0(2131746692, null)));
            arrayList2.add(new ic4(R.drawable.menu_feature_status, 32, ii6.M0(2131746701, null), ii6.M0(2131746700, null)));
            arrayList2.add(new ic4(R.drawable.menu_premium_away, 33, ii6.M0(2131746708, null), ii6.M0(2131746707, null)));
            arrayList2.add(new ic4(R.drawable.menu_premium_chatbot, 34, ii6.M0(2131746703, null), ii6.M0(2131746702, null)));
            arrayList2.add(new ic4(R.drawable.menu_feature_intro, 36, ii6.M0(2131746699, null), ii6.M0(2131746698, null)));
            arrayList2.add(new ic4(R.drawable.menu_premium_chatlink, 37, ii6.M0(2131746706, null), ii6.M0(2131746705, null)));
            if (sparseIntArray != null) {
                Collections.sort(arrayList2, new s01(sparseIntArray, (byte) 5));
            }
            arrayList.add(new ic4(0));
            arrayList.addAll(arrayList2);
            arrayList.add(new ic4(2));
            Bitmap createBitmap = Bitmap.createBitmap(arrayList.size(), 1, Bitmap.Config.ARGB_8888);
            this.e = createBitmap;
            Canvas canvas = new Canvas(createBitmap);
            Paint paint = new Paint();
            paint.setShader(new LinearGradient(0.0f, 0.0f, createBitmap.getWidth(), 0.0f, new int[]{eyb.v0(null, eyb.uk, false), eyb.v0(null, eyb.vk, false), eyb.v0(null, eyb.wk, false), eyb.v0(null, eyb.xk, false)}, (float[]) null, Shader.TileMode.CLAMP));
            canvas.drawRect(0.0f, 0.0f, createBitmap.getWidth(), createBitmap.getHeight(), paint);
        }
        sparseIntArray = null;
        if (sparseIntArray != null) {
        }
        arrayList.add(new ic4(0));
        arrayList.addAll(arrayList2);
        arrayList.add(new ic4(2));
        Bitmap createBitmap2 = Bitmap.createBitmap(arrayList.size(), 1, Bitmap.Config.ARGB_8888);
        this.e = createBitmap2;
        Canvas canvas2 = new Canvas(createBitmap2);
        Paint paint2 = new Paint();
        paint2.setShader(new LinearGradient(0.0f, 0.0f, createBitmap2.getWidth(), 0.0f, new int[]{eyb.v0(null, eyb.uk, false), eyb.v0(null, eyb.vk, false), eyb.v0(null, eyb.wk, false), eyb.v0(null, eyb.xk, false)}, (float[]) null, Shader.TileMode.CLAMP));
        canvas2.drawRect(0.0f, 0.0f, createBitmap2.getWidth(), createBitmap2.getHeight(), paint2);
    }
}
