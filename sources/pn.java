// default package

import org.telegram.messenger.ImageReceiver;
import org.telegram.ui.Components.ClippingImageView;
import org.telegram.ui.Components.PollVotesAlert$UserCell;
import org.telegram.ui.PhotoViewer;
import org.telegram.ui.SecretMediaViewer;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class pn extends ro {
    public final /* synthetic */ byte b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ pn(String str, byte b) {
        super(str, (byte) 0);
        this.b = b;
    }

    @Override // ro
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
                ((yh3) obj).setClipProgress(f);
                break;
            case 5:
                ((i31) obj).setInOutOffset(f);
                break;
            case 6:
                kw1.Md = (int) f;
                break;
            case 7:
                ((vd2) obj).setTimeAlpha(f);
                break;
            case 8:
                ((la7) obj).d = f;
                break;
            case 9:
                ((z52) obj).b(f);
                break;
            case 10:
                ((PollVotesAlert$UserCell) obj).setPlaceholderAlpha(f);
                break;
            case 11:
                ((lz8) obj).setCrossfadeProgress(f);
                break;
            case 12:
                p99 p99Var = (p99) obj;
                p99Var.H = f;
                p99Var.c();
                p99Var.invalidateSelf();
                break;
            case 13:
                p99 p99Var2 = (p99) obj;
                p99Var2.I = f;
                p99Var2.invalidateSelf();
                break;
            case 14:
                ((SecretMediaViewer) obj).setVideoCrossfadeAlpha(f);
                break;
            case 15:
                ((SecretMediaViewer) obj).setAnimationValue(f);
                break;
            case 16:
                b6a b6aVar = (b6a) obj;
                if (b6aVar.a != f) {
                    b6aVar.a = f;
                    SecretMediaViewer secretMediaViewer = b6aVar.r;
                    secretMediaViewer.R.setAlpha(f);
                    if (!b6aVar.b) {
                        if (b6aVar.c) {
                            b6aVar.setTranslationY((1.0f - f) * bm.O(24.0f));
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
                        loc locVar = secretMediaViewer.P;
                        if (locVar.y != f2) {
                            locVar.y = f2;
                            locVar.v.invalidate();
                            break;
                        }
                    }
                }
                break;
            case 17:
                ktb ktbVar = (ktb) obj;
                ktbVar.setAnimationProgress(f);
                ktbVar.invalidate();
                break;
            case 18:
                ltb ltbVar = (ltb) obj;
                ltbVar.setAnimationProgress(f);
                ltbVar.invalidate();
                break;
            case 19:
                jub jubVar = (jub) obj;
                jubVar.setAnimationProgress(f);
                jubVar.invalidate();
                break;
            default:
                ((nkc) obj).C0(f);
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
                return Float.valueOf(((yh3) obj).getClipProgress());
            case 5:
                return Float.valueOf(((i31) obj).inOutOffset);
            case 6:
                return Float.valueOf(kw1.Md);
            case 7:
                return Float.valueOf(((vd2) obj).getTimeAlpha());
            case 8:
                return Float.valueOf(((la7) obj).d);
            case 9:
                return Float.valueOf(((z52) obj).d);
            case 10:
                return Float.valueOf(((PollVotesAlert$UserCell) obj).getPlaceholderAlpha());
            case 11:
                return Float.valueOf(((lz8) obj).T);
            case 12:
                return Float.valueOf(((p99) obj).H);
            case 13:
                return Float.valueOf(((p99) obj).I);
            case 14:
                return Float.valueOf(((SecretMediaViewer) obj).getVideoCrossfadeAlpha());
            case 15:
                return Float.valueOf(((SecretMediaViewer) obj).getAnimationValue());
            case 16:
                return Float.valueOf(((b6a) obj).a);
            case 17:
                return Float.valueOf(((ktb) obj).s);
            case 18:
                return Float.valueOf(((ltb) obj).h);
            case 19:
                return Float.valueOf(((jub) obj).f);
            default:
                return Float.valueOf(((nkc) obj).u1);
        }
    }
}
