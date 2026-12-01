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

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public final class sa4 extends wg0 {
    public final ArrayList d;
    public final Bitmap e;
    public final boolean f;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:6:0x01dd  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public sa4(int i, atb atbVar, Context context) {
        super(context, atbVar);
        SparseIntArray sparseIntArray;
        ArrayList arrayList = new ArrayList();
        this.d = arrayList;
        this.f = i;
        ArrayList arrayList2 = new ArrayList();
        fg7 s1 = fg7.s1(dgc.t0);
        if (i == 0) {
            arrayList2.add(new qa4(R.drawable.msg_stories_order, 20, ue6.M0(2131746658, null), ue6.M0(2131746657, null)));
            arrayList2.add(new qa4(R.drawable.msg_stories_stealth, 15, ue6.M0(2131746652, null), ue6.M0(2131746651, null)));
            arrayList2.add(new qa4(R.drawable.menu_quality_hd, 25, ue6.M0(2131746656, null), ue6.M0(2131746655, null)));
            arrayList2.add(new qa4(R.drawable.msg_stories_views, 16, ue6.M0(2131746650, null), ue6.M0(2131746649, null)));
            arrayList2.add(new qa4(R.drawable.msg_stories_timer, 17, ue6.M0(2131746662, null), ue6.M0(2131746661, null)));
            arrayList2.add(new qa4(R.drawable.msg_stories_save, 18, ue6.M0(2131746654, null), ue6.M0(2131746653, null)));
            arrayList2.add(new qa4(R.drawable.msg_stories_caption, 21, ue6.M0(2131746664, null), ue6.M0(2131746663, null)));
            arrayList2.add(new qa4(R.drawable.msg_stories_link, 19, ue6.M0(2131746660, null), ue6.M0(2131746659, null)));
        } else if (i == 1) {
            sparseIntArray = s1.F0;
            arrayList2.add(new qa4(R.drawable.menu_premium_location, 29, ue6.M0(2131746772, null), ue6.M0(2131746771, null)));
            arrayList2.add(new qa4(R.drawable.menu_premium_clock, 30, ue6.M0(2131746770, null), ue6.M0(2131746769, null)));
            arrayList2.add(new qa4(R.drawable.menu_quickreply, 31, ue6.M0(2131746768, null), ue6.M0(2131746767, null)));
            arrayList2.add(new qa4(R.drawable.menu_feature_status, 32, ue6.M0(2131746776, null), ue6.M0(2131746775, null)));
            arrayList2.add(new qa4(R.drawable.menu_premium_away, 33, ue6.M0(2131746783, null), ue6.M0(2131746782, null)));
            arrayList2.add(new qa4(R.drawable.menu_premium_chatbot, 34, ue6.M0(2131746778, null), ue6.M0(2131746777, null)));
            arrayList2.add(new qa4(R.drawable.menu_feature_intro, 36, ue6.M0(2131746774, null), ue6.M0(2131746773, null)));
            arrayList2.add(new qa4(R.drawable.menu_premium_chatlink, 37, ue6.M0(2131746781, null), ue6.M0(2131746780, null)));
            if (sparseIntArray != null) {
                Collections.sort(arrayList2, new vz0(sparseIntArray, (byte) 4));
            }
            arrayList.add(new qa4(0));
            arrayList.addAll(arrayList2);
            arrayList.add(new qa4(2));
            Bitmap createBitmap = Bitmap.createBitmap(arrayList.size(), 1, Bitmap.Config.ARGB_8888);
            this.e = createBitmap;
            Canvas canvas = new Canvas(createBitmap);
            Paint paint = new Paint();
            paint.setShader(new LinearGradient(0.0f, 0.0f, createBitmap.getWidth(), 0.0f, new int[]{etb.w0(null, etb.Ck, false), etb.w0(null, etb.Dk, false), etb.w0(null, etb.Ek, false), etb.w0(null, etb.Fk, false)}, (float[]) null, Shader.TileMode.CLAMP));
            canvas.drawRect(0.0f, 0.0f, createBitmap.getWidth(), createBitmap.getHeight(), paint);
        }
        sparseIntArray = null;
        if (sparseIntArray != null) {
        }
        arrayList.add(new qa4(0));
        arrayList.addAll(arrayList2);
        arrayList.add(new qa4(2));
        Bitmap createBitmap2 = Bitmap.createBitmap(arrayList.size(), 1, Bitmap.Config.ARGB_8888);
        this.e = createBitmap2;
        Canvas canvas2 = new Canvas(createBitmap2);
        Paint paint2 = new Paint();
        paint2.setShader(new LinearGradient(0.0f, 0.0f, createBitmap2.getWidth(), 0.0f, new int[]{etb.w0(null, etb.Ck, false), etb.w0(null, etb.Dk, false), etb.w0(null, etb.Ek, false), etb.w0(null, etb.Fk, false)}, (float[]) null, Shader.TileMode.CLAMP));
        canvas2.drawRect(0.0f, 0.0f, createBitmap2.getWidth(), createBitmap2.getHeight(), paint2);
    }
}
