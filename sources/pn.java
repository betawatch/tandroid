// default package

import org.telegram.messenger.ImageReceiver;
import org.telegram.ui.Components.ClippingImageView;
import org.telegram.ui.Components.PollVotesAlert$UserCell;
import org.telegram.ui.PhotoViewer;
import org.telegram.ui.SecretMediaViewer;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class pn extends so {
    public final /* synthetic */ byte b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ pn(String str, byte b) {
        super(str, (byte) 0);
        this.b = b;
    }

    @Override // so
    public final void c(Object obj, float f) {
        switch (this.b) {
            case 0:
                qn qnVar = (qn) obj;
                if (qnVar.e != f) {
                    qnVar.e = f;
                    qnVar.g.invalidate();
                    break;
                }
                break;
            case 1:
                ((ImageReceiver) obj).i1 = f;
                break;
            case 2:
                ((ClippingImageView) obj).setAnimationProgress(f);
                break;
            case 3:
                ((PhotoViewer) obj).setAnimationValue(f);
                break;
            case 4:
                ((ki3) obj).setClipProgress(f);
                break;
            case 5:
                ((i31) obj).setInOutOffset(f);
                break;
            case 6:
                gw1.Pd = (int) f;
                break;
            case 7:
                ((yd2) obj).setTimeAlpha(f);
                break;
            case 8:
                ((za7) obj).d = f;
                break;
            case 9:
                ((v52) obj).b(f);
                break;
            case 10:
                ((PollVotesAlert$UserCell) obj).setPlaceholderAlpha(f);
                break;
            case 11:
                ((l09) obj).setCrossfadeProgress(f);
                break;
            case 12:
                na9 na9Var = (na9) obj;
                na9Var.H = f;
                na9Var.c();
                na9Var.invalidateSelf();
                break;
            case 13:
                na9 na9Var2 = (na9) obj;
                na9Var2.I = f;
                na9Var2.invalidateSelf();
                break;
            case 14:
                ((SecretMediaViewer) obj).setVideoCrossfadeAlpha(f);
                break;
            case 15:
                ((SecretMediaViewer) obj).setAnimationValue(f);
                break;
            case 16:
                d7a d7aVar = (d7a) obj;
                if (d7aVar.a != f) {
                    d7aVar.a = f;
                    SecretMediaViewer secretMediaViewer = d7aVar.r;
                    secretMediaViewer.R.setAlpha(f);
                    if (!d7aVar.b) {
                        if (d7aVar.c) {
                            d7aVar.setTranslationY((1.0f - f) * bm.O(24.0f));
                        }
                        secretMediaViewer.Q.setAlpha(f);
                        break;
                    } else {
                        secretMediaViewer.R.setPivotX(r3.getWidth());
                        secretMediaViewer.R.setPivotY(r3.getHeight());
                        float f2 = 1.0f - f;
                        float f3 = 1.0f - (0.1f * f2);
                        secretMediaViewer.R.setScaleX(f3);
                        secretMediaViewer.R.setScaleY(f3);
                        gqc gqcVar = secretMediaViewer.P;
                        if (gqcVar.y != f2) {
                            gqcVar.y = f2;
                            gqcVar.v.invalidate();
                            break;
                        }
                    }
                }
                break;
            case 17:
                evb evbVar = (evb) obj;
                evbVar.setAnimationProgress(f);
                evbVar.invalidate();
                break;
            case 18:
                fvb fvbVar = (fvb) obj;
                fvbVar.setAnimationProgress(f);
                fvbVar.invalidate();
                break;
            case 19:
                dwb dwbVar = (dwb) obj;
                dwbVar.setAnimationProgress(f);
                dwbVar.invalidate();
                break;
            default:
                ((jmc) obj).C0(f);
                break;
        }
    }

    @Override // android.util.Property
    public final Object get(Object obj) {
        switch (this.b) {
            case 0:
                return Float.valueOf(((qn) obj).e);
            case 1:
                return Float.valueOf(((ImageReceiver) obj).i1);
            case 2:
                return Float.valueOf(((ClippingImageView) obj).getAnimationProgress());
            case 3:
                return Float.valueOf(((PhotoViewer) obj).getAnimationValue());
            case 4:
                return Float.valueOf(((ki3) obj).getClipProgress());
            case 5:
                return Float.valueOf(((i31) obj).inOutOffset);
            case 6:
                return Float.valueOf(gw1.Pd);
            case 7:
                return Float.valueOf(((yd2) obj).getTimeAlpha());
            case 8:
                return Float.valueOf(((za7) obj).d);
            case 9:
                return Float.valueOf(((v52) obj).d);
            case 10:
                return Float.valueOf(((PollVotesAlert$UserCell) obj).getPlaceholderAlpha());
            case 11:
                return Float.valueOf(((l09) obj).T);
            case 12:
                return Float.valueOf(((na9) obj).H);
            case 13:
                return Float.valueOf(((na9) obj).I);
            case 14:
                return Float.valueOf(((SecretMediaViewer) obj).getVideoCrossfadeAlpha());
            case 15:
                return Float.valueOf(((SecretMediaViewer) obj).getAnimationValue());
            case 16:
                return Float.valueOf(((d7a) obj).a);
            case 17:
                return Float.valueOf(((evb) obj).s);
            case 18:
                return Float.valueOf(((fvb) obj).h);
            case 19:
                return Float.valueOf(((dwb) obj).f);
            default:
                return Float.valueOf(((jmc) obj).u1);
        }
    }
}
