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

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class ub4 extends uh0 {
    public final ArrayList d;
    public final Bitmap e;
    public final boolean f;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:6:0x01dd  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public ub4(int i, iwb iwbVar, Context context) {
        super(context, iwbVar);
        SparseIntArray sparseIntArray;
        ArrayList arrayList = new ArrayList();
        this.d = arrayList;
        this.f = i;
        ArrayList arrayList2 = new ArrayList();
        xi7 s1 = xi7.s1(njc.t0);
        if (i == 0) {
            arrayList2.add(new sb4(R.drawable.msg_stories_order, 20, kh6.M0(2131746607, null), kh6.M0(2131746606, null)));
            arrayList2.add(new sb4(R.drawable.msg_stories_stealth, 15, kh6.M0(2131746601, null), kh6.M0(2131746600, null)));
            arrayList2.add(new sb4(R.drawable.menu_quality_hd, 25, kh6.M0(2131746605, null), kh6.M0(2131746604, null)));
            arrayList2.add(new sb4(R.drawable.msg_stories_views, 16, kh6.M0(2131746599, null), kh6.M0(2131746598, null)));
            arrayList2.add(new sb4(R.drawable.msg_stories_timer, 17, kh6.M0(2131746611, null), kh6.M0(2131746610, null)));
            arrayList2.add(new sb4(R.drawable.msg_stories_save, 18, kh6.M0(2131746603, null), kh6.M0(2131746602, null)));
            arrayList2.add(new sb4(R.drawable.msg_stories_caption, 21, kh6.M0(2131746613, null), kh6.M0(2131746612, null)));
            arrayList2.add(new sb4(R.drawable.msg_stories_link, 19, kh6.M0(2131746609, null), kh6.M0(2131746608, null)));
        } else if (i == 1) {
            sparseIntArray = s1.H0;
            arrayList2.add(new sb4(R.drawable.menu_premium_location, 29, kh6.M0(2131746721, null), kh6.M0(2131746720, null)));
            arrayList2.add(new sb4(R.drawable.menu_premium_clock, 30, kh6.M0(2131746719, null), kh6.M0(2131746718, null)));
            arrayList2.add(new sb4(R.drawable.menu_quickreply, 31, kh6.M0(2131746717, null), kh6.M0(2131746716, null)));
            arrayList2.add(new sb4(R.drawable.menu_feature_status, 32, kh6.M0(2131746725, null), kh6.M0(2131746724, null)));
            arrayList2.add(new sb4(R.drawable.menu_premium_away, 33, kh6.M0(2131746732, null), kh6.M0(2131746731, null)));
            arrayList2.add(new sb4(R.drawable.menu_premium_chatbot, 34, kh6.M0(2131746727, null), kh6.M0(2131746726, null)));
            arrayList2.add(new sb4(R.drawable.menu_feature_intro, 36, kh6.M0(2131746723, null), kh6.M0(2131746722, null)));
            arrayList2.add(new sb4(R.drawable.menu_premium_chatlink, 37, kh6.M0(2131746730, null), kh6.M0(2131746729, null)));
            if (sparseIntArray != null) {
                Collections.sort(arrayList2, new s01(sparseIntArray, (byte) 5));
            }
            arrayList.add(new sb4(0));
            arrayList.addAll(arrayList2);
            arrayList.add(new sb4(2));
            Bitmap createBitmap = Bitmap.createBitmap(arrayList.size(), 1, Bitmap.Config.ARGB_8888);
            this.e = createBitmap;
            Canvas canvas = new Canvas(createBitmap);
            Paint paint = new Paint();
            paint.setShader(new LinearGradient(0.0f, 0.0f, createBitmap.getWidth(), 0.0f, new int[]{nwb.x0(null, nwb.Ak, false), nwb.x0(null, nwb.Bk, false), nwb.x0(null, nwb.Ck, false), nwb.x0(null, nwb.Dk, false)}, (float[]) null, Shader.TileMode.CLAMP));
            canvas.drawRect(0.0f, 0.0f, createBitmap.getWidth(), createBitmap.getHeight(), paint);
        }
        sparseIntArray = null;
        if (sparseIntArray != null) {
        }
        arrayList.add(new sb4(0));
        arrayList.addAll(arrayList2);
        arrayList.add(new sb4(2));
        Bitmap createBitmap2 = Bitmap.createBitmap(arrayList.size(), 1, Bitmap.Config.ARGB_8888);
        this.e = createBitmap2;
        Canvas canvas2 = new Canvas(createBitmap2);
        Paint paint2 = new Paint();
        paint2.setShader(new LinearGradient(0.0f, 0.0f, createBitmap2.getWidth(), 0.0f, new int[]{nwb.x0(null, nwb.Ak, false), nwb.x0(null, nwb.Bk, false), nwb.x0(null, nwb.Ck, false), nwb.x0(null, nwb.Dk, false)}, (float[]) null, Shader.TileMode.CLAMP));
        canvas2.drawRect(0.0f, 0.0f, createBitmap2.getWidth(), createBitmap2.getHeight(), paint2);
    }
}
