// default package

import org.telegram.messenger.ImageReceiver;
import org.telegram.ui.Components.ClippingImageView;
import org.telegram.ui.Components.PollVotesAlert$UserCell;
import org.telegram.ui.PhotoViewer;
import org.telegram.ui.SecretMediaViewer;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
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
                ((ji3) obj).setClipProgress(f);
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
                ((ta7) obj).d = f;
                break;
            case 9:
                ((v52) obj).b(f);
                break;
            case 10:
                ((PollVotesAlert$UserCell) obj).setPlaceholderAlpha(f);
                break;
            case 11:
                ((d09) obj).setCrossfadeProgress(f);
                break;
            case 12:
                ha9 ha9Var = (ha9) obj;
                ha9Var.H = f;
                ha9Var.c();
                ha9Var.invalidateSelf();
                break;
            case 13:
                ha9 ha9Var2 = (ha9) obj;
                ha9Var2.I = f;
                ha9Var2.invalidateSelf();
                break;
            case 14:
                ((SecretMediaViewer) obj).setVideoCrossfadeAlpha(f);
                break;
            case 15:
                ((SecretMediaViewer) obj).setAnimationValue(f);
                break;
            case 16:
                x6a x6aVar = (x6a) obj;
                if (x6aVar.a != f) {
                    x6aVar.a = f;
                    SecretMediaViewer secretMediaViewer = x6aVar.r;
                    secretMediaViewer.R.setAlpha(f);
                    if (!x6aVar.b) {
                        if (x6aVar.c) {
                            x6aVar.setTranslationY((1.0f - f) * bm.O(24.0f));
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
                        upc upcVar = secretMediaViewer.P;
                        if (upcVar.y != f2) {
                            upcVar.y = f2;
                            upcVar.v.invalidate();
                            break;
                        }
                    }
                }
                break;
            case 17:
                tub tubVar = (tub) obj;
                tubVar.setAnimationProgress(f);
                tubVar.invalidate();
                break;
            case 18:
                uub uubVar = (uub) obj;
                uubVar.setAnimationProgress(f);
                uubVar.invalidate();
                break;
            case 19:
                svb svbVar = (svb) obj;
                svbVar.setAnimationProgress(f);
                svbVar.invalidate();
                break;
            default:
                ((xlc) obj).C0(f);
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
                return Float.valueOf(((ji3) obj).getClipProgress());
            case 5:
                return Float.valueOf(((i31) obj).inOutOffset);
            case 6:
                return Float.valueOf(gw1.Pd);
            case 7:
                return Float.valueOf(((yd2) obj).getTimeAlpha());
            case 8:
                return Float.valueOf(((ta7) obj).d);
            case 9:
                return Float.valueOf(((v52) obj).d);
            case 10:
                return Float.valueOf(((PollVotesAlert$UserCell) obj).getPlaceholderAlpha());
            case 11:
                return Float.valueOf(((d09) obj).T);
            case 12:
                return Float.valueOf(((ha9) obj).H);
            case 13:
                return Float.valueOf(((ha9) obj).I);
            case 14:
                return Float.valueOf(((SecretMediaViewer) obj).getVideoCrossfadeAlpha());
            case 15:
                return Float.valueOf(((SecretMediaViewer) obj).getAnimationValue());
            case 16:
                return Float.valueOf(((x6a) obj).a);
            case 17:
                return Float.valueOf(((tub) obj).s);
            case 18:
                return Float.valueOf(((uub) obj).h);
            case 19:
                return Float.valueOf(((svb) obj).f);
            default:
                return Float.valueOf(((xlc) obj).u1);
        }
    }
}
