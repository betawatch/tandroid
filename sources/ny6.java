// default package

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import java.io.IOException;
import java.util.ArrayList;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes.dex */
public final class ny6 extends cc9 {
    public final ArrayList c = new ArrayList();
    public final LayoutInflater d;
    public final Drawable e;
    public final Drawable f;
    public final Drawable h;
    public final Drawable n;
    public final /* synthetic */ oy6 r;

    public ny6(oy6 oy6Var) {
        this.r = oy6Var;
        Context context = oy6Var.n;
        this.d = LayoutInflater.from(context);
        this.e = lze.d(context, R.attr.mediaRouteDefaultIconDrawable);
        this.f = lze.d(context, R.attr.mediaRouteTvIconDrawable);
        this.h = lze.d(context, R.attr.mediaRouteSpeakerIconDrawable);
        this.n = lze.d(context, R.attr.mediaRouteSpeakerGroupIconDrawable);
        D();
    }

    public final void D() {
        ArrayList arrayList = this.c;
        arrayList.clear();
        oy6 oy6Var = this.r;
        arrayList.add(new ly6(oy6Var.n.getString(R.string.mr_chooser_title)));
        ArrayList arrayList2 = oy6Var.s;
        int size = arrayList2.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList2.get(i);
            i++;
            arrayList.add(new ly6((mz6) obj));
        }
        f();
    }

    @Override // cc9
    public final int b() {
        return this.c.size();
    }

    @Override // cc9
    public final int d(int i) {
        return ((ly6) this.c.get(i)).b;
    }

    /* JADX WARN: Code restructure failed: missing block: B:24:0x0054, code lost:
    
        if (r1 != null) goto L25;
     */
    @Override // cc9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void t(zc9 zc9Var, int i) {
        Drawable createFromStream;
        int d = d(i);
        ly6 ly6Var = (ly6) this.c.get(i);
        byte b = 1;
        if (d == 1) {
            ((ky6) zc9Var).v.setText(ly6Var.a.toString());
            return;
        }
        if (d != 2) {
            Log.w("RecyclerAdapter", "Cannot bind item to ViewHolder because of wrong view type");
            return;
        }
        my6 my6Var = (my6) zc9Var;
        mz6 mz6Var = (mz6) ly6Var.a;
        View view = my6Var.v;
        view.setVisibility(0);
        my6Var.x.setVisibility(4);
        view.setOnClickListener(new ee3(my6Var, mz6Var, b));
        my6Var.y.setText(mz6Var.d);
        ImageView imageView = my6Var.w;
        ny6 ny6Var = my6Var.z;
        Uri uri = mz6Var.f;
        if (uri != null) {
            try {
                createFromStream = Drawable.createFromStream(ny6Var.r.n.getContentResolver().openInputStream(uri), null);
            } catch (IOException e) {
                Log.w("RecyclerAdapter", "Failed to load " + uri, e);
            }
        }
        int i2 = mz6Var.n;
        createFromStream = i2 != 1 ? i2 != 2 ? mz6Var.e() ? ny6Var.n : ny6Var.e : ny6Var.h : ny6Var.f;
        imageView.setImageDrawable(createFromStream);
    }

    @Override // cc9
    public final zc9 x(ViewGroup viewGroup, int i) {
        LayoutInflater layoutInflater = this.d;
        if (i != 1) {
            if (i == 2) {
                return new my6(this, layoutInflater.inflate(R.layout.mr_picker_route_item, viewGroup, false));
            }
            rmb.c();
            return null;
        }
        View inflate = layoutInflater.inflate(R.layout.mr_picker_header_item, viewGroup, false);
        ky6 ky6Var = new ky6(inflate);
        ky6Var.v = (TextView) inflate.findViewById(R.id.mr_picker_header_name);
        return ky6Var;
    }
}
