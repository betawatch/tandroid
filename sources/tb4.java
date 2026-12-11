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

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class tb4 extends vh0 {
    public final ArrayList d;
    public final Bitmap e;
    public final boolean f;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:6:0x01dd  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public tb4(int i, ewb ewbVar, Context context) {
        super(context, ewbVar);
        SparseIntArray sparseIntArray;
        ArrayList arrayList = new ArrayList();
        this.d = arrayList;
        this.f = i;
        ArrayList arrayList2 = new ArrayList();
        li7 s1 = li7.s1(djc.t0);
        if (i == 0) {
            arrayList2.add(new rb4(R.drawable.msg_stories_order, 20, jh6.M0(2131746599, null), jh6.M0(2131746598, null)));
            arrayList2.add(new rb4(R.drawable.msg_stories_stealth, 15, jh6.M0(2131746593, null), jh6.M0(2131746592, null)));
            arrayList2.add(new rb4(R.drawable.menu_quality_hd, 25, jh6.M0(2131746597, null), jh6.M0(2131746596, null)));
            arrayList2.add(new rb4(R.drawable.msg_stories_views, 16, jh6.M0(2131746591, null), jh6.M0(2131746590, null)));
            arrayList2.add(new rb4(R.drawable.msg_stories_timer, 17, jh6.M0(2131746603, null), jh6.M0(2131746602, null)));
            arrayList2.add(new rb4(R.drawable.msg_stories_save, 18, jh6.M0(2131746595, null), jh6.M0(2131746594, null)));
            arrayList2.add(new rb4(R.drawable.msg_stories_caption, 21, jh6.M0(2131746605, null), jh6.M0(2131746604, null)));
            arrayList2.add(new rb4(R.drawable.msg_stories_link, 19, jh6.M0(2131746601, null), jh6.M0(2131746600, null)));
        } else if (i == 1) {
            sparseIntArray = s1.H0;
            arrayList2.add(new rb4(R.drawable.menu_premium_location, 29, jh6.M0(2131746713, null), jh6.M0(2131746712, null)));
            arrayList2.add(new rb4(R.drawable.menu_premium_clock, 30, jh6.M0(2131746711, null), jh6.M0(2131746710, null)));
            arrayList2.add(new rb4(R.drawable.menu_quickreply, 31, jh6.M0(2131746709, null), jh6.M0(2131746708, null)));
            arrayList2.add(new rb4(R.drawable.menu_feature_status, 32, jh6.M0(2131746717, null), jh6.M0(2131746716, null)));
            arrayList2.add(new rb4(R.drawable.menu_premium_away, 33, jh6.M0(2131746724, null), jh6.M0(2131746723, null)));
            arrayList2.add(new rb4(R.drawable.menu_premium_chatbot, 34, jh6.M0(2131746719, null), jh6.M0(2131746718, null)));
            arrayList2.add(new rb4(R.drawable.menu_feature_intro, 36, jh6.M0(2131746715, null), jh6.M0(2131746714, null)));
            arrayList2.add(new rb4(R.drawable.menu_premium_chatlink, 37, jh6.M0(2131746722, null), jh6.M0(2131746721, null)));
            if (sparseIntArray != null) {
                Collections.sort(arrayList2, new s01(sparseIntArray, (byte) 5));
            }
            arrayList.add(new rb4(0));
            arrayList.addAll(arrayList2);
            arrayList.add(new rb4(2));
            Bitmap createBitmap = Bitmap.createBitmap(arrayList.size(), 1, Bitmap.Config.ARGB_8888);
            this.e = createBitmap;
            Canvas canvas = new Canvas(createBitmap);
            Paint paint = new Paint();
            paint.setShader(new LinearGradient(0.0f, 0.0f, createBitmap.getWidth(), 0.0f, new int[]{jwb.x0(null, jwb.Ak, false), jwb.x0(null, jwb.Bk, false), jwb.x0(null, jwb.Ck, false), jwb.x0(null, jwb.Dk, false)}, (float[]) null, Shader.TileMode.CLAMP));
            canvas.drawRect(0.0f, 0.0f, createBitmap.getWidth(), createBitmap.getHeight(), paint);
        }
        sparseIntArray = null;
        if (sparseIntArray != null) {
        }
        arrayList.add(new rb4(0));
        arrayList.addAll(arrayList2);
        arrayList.add(new rb4(2));
        Bitmap createBitmap2 = Bitmap.createBitmap(arrayList.size(), 1, Bitmap.Config.ARGB_8888);
        this.e = createBitmap2;
        Canvas canvas2 = new Canvas(createBitmap2);
        Paint paint2 = new Paint();
        paint2.setShader(new LinearGradient(0.0f, 0.0f, createBitmap2.getWidth(), 0.0f, new int[]{jwb.x0(null, jwb.Ak, false), jwb.x0(null, jwb.Bk, false), jwb.x0(null, jwb.Ck, false), jwb.x0(null, jwb.Dk, false)}, (float[]) null, Shader.TileMode.CLAMP));
        canvas2.drawRect(0.0f, 0.0f, createBitmap2.getWidth(), createBitmap2.getHeight(), paint2);
    }
}
